package com.example.misinfo.floatingWindow


import android.annotation.SuppressLint
import android.app.*
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.PixelFormat
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.IBinder
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.core.net.toUri
import com.example.misinfo.CreatedScreenshotService
import com.example.misinfo.R
import com.example.misinfo.utils.FloatingWindowNotificationChannel
import com.example.misinfo.utils.isThereAFloatingButton
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


@SuppressLint("WrongConstant")
class FloatingWindowService : Service() {
    private val TAG = "FloatingWindowService"
    private var resultCode = 0
    private var resultData: Intent? = null

    private lateinit var window: FloatingWindow

    private val displayMetrics by lazy { resources.displayMetrics }
    private val mScreenDensity by lazy { displayMetrics.densityDpi }
    private val windowWidth by lazy { displayMetrics.widthPixels }
    private val windowHeight by lazy { displayMetrics.heightPixels }

    private lateinit var mMediaProjectionManager: MediaProjectionManager
    private lateinit var mediaProjection: MediaProjection
    private var virtualDisplay: VirtualDisplay? = null
    private lateinit var createdScreenshotService: CreatedScreenshotService

    private val mImageReader: ImageReader by lazy {
        //ImageReader.newInstance(windowWidth, windowHeight, ImageFormat.JPEG , 2) //ImageFormat.RGB_565
        ImageReader.newInstance(windowWidth, windowHeight, PixelFormat.RGBA_8888, 5);
    }

    private lateinit var notificationManager: NotificationManager

    override fun onBind(intent: Intent): IBinder? = null

    //this function is the first to be called after the service has been initialized
    //after the the code and data/intent from mainactivity are being copied to the local variables
    @RequiresApi(Build.VERSION_CODES.S)
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        resultCode = intent!!.getIntExtra(EXTRA_RESULT_CODE, 1);
        resultData = intent.getParcelableExtra(EXTRA_DATA);
        //it's essential to run a notification before create a mediaProjection instance
        //otherwise you will get an error
        initRunningTipNotification()
        //create mediaProjection instance which is responsible for taking screenshots
        mediaProjection = getMediaProjection()!!
        //create virtualDisplay by copying the content of the current screen into mImageReader
        createVirtualDisplay()
        createdScreenshotService = CreatedScreenshotService(applicationContext)
        //after creating everything we can draw the floating window
        window = FloatingWindow(applicationContext, this)
        window.drawFloatingWindow()
        return super.onStartCommand(intent, flags, startId)
    }

    companion object {
        val EXTRA_RESULT_CODE = "resultcode"
        val EXTRA_DATA = "data"
        //This function is static and is used to send Intents from MainActivity to Service to capture Screenshot
        fun newIntent(context: Context, resultCode: Int, data: Intent): Intent {
            val intent = Intent(context, FloatingWindowService::class.java)
            intent.putExtra(EXTRA_RESULT_CODE, resultCode)
            intent.putExtra(EXTRA_DATA, data)
            return intent
        }
    }

    private fun initRunningTipNotification() {
        val builder = Notification.Builder(this, FloatingWindowNotificationChannel)

        builder.setContentText("Floating Window Mode")
            .setSmallIcon(R.drawable.screenshot_fill0_wght400_grad0_opsz48)

        notificationManager =
            getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        val channel = NotificationChannel(
            FloatingWindowNotificationChannel,
            "Floating Window Notification Channel",
            NotificationManager.IMPORTANCE_HIGH
        )

        notificationManager.createNotificationChannel(channel)
        builder.setChannelId(FloatingWindowNotificationChannel)
        startForeground(100, builder.build())
    }


    @RequiresApi(Build.VERSION_CODES.S)
    fun deleteServiceNotificationView() {
        Toast.makeText(
            this.applicationContext,
            "Stopping service",
            Toast.LENGTH_SHORT
        ).show()
        this@FloatingWindowService.stopSelf()
        notificationManager.deleteNotificationChannel(FloatingWindowNotificationChannel)
        window.removeView()
        isThereAFloatingButton = false
    }

    private fun createVirtualDisplay() {
        virtualDisplay = mediaProjection.createVirtualDisplay(
            "ScreenCapture",
            windowWidth,
            windowHeight,
            mScreenDensity,
            DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
            mImageReader.surface,
            null,
            null
        )
    }
    fun takeScreenshot() {
        Log.i(TAG, "take screenshot")
        createVirtualDisplay()
        //take and save screenshot
        val saved = saveScreenshot()
        if (saved != "") {
            createdScreenshotService.showNotification("A screenshot has been taken!", saved)
            Log.i(TAG, "takeScreenshot for $windowWidth x $windowHeight surface")
        }
    }

    private fun saveScreenshot(): String {
        val image = mImageReader.acquireNextImage()
        if (image == null) {
            Toast.makeText(applicationContext, "Image shouldn't be null!", Toast.LENGTH_SHORT)
                .show()
            return ""
        }
        val width = image.width
        val height = image.height
        val planes = image.planes
        val buffer = planes[0].buffer
        val pixelStride = planes[0].pixelStride
        val rowStride = planes[0].rowStride
        val rowPadding = rowStride - pixelStride * width

        val bitmap =
            Bitmap.createBitmap(width + rowPadding / pixelStride, height, Bitmap.Config.ARGB_8888)
        bitmap.copyPixelsFromBuffer(buffer)
        image.close()

        val current = LocalDateTime.now()

        val formatter = DateTimeFormatter.ofPattern("yyyyMMddHms");
        val formatted = current.format(formatter)

        val filePath = Environment.getExternalStorageDirectory()
            .toString() + "/Download/" + "screenshot" + formatted + ".jpg"
        val fileScreenshot = File(filePath)
        val fileOutputStream: FileOutputStream?
        try {
            fileOutputStream = FileOutputStream(fileScreenshot)
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)
            fileOutputStream.flush()
            fileOutputStream.close()
            Log.i(TAG, "Screenshot saved successfully")
            Log.i(TAG, fileScreenshot.toUri().toString())
            Log.i(TAG, Uri.encode(fileScreenshot.toUri().toString()))
            return Uri.encode(fileScreenshot.toUri().toString())
        } catch (e: IOException) {
            e.printStackTrace()
            Log.i(TAG, "IOException caused by $e")
            return ""
        } catch (e: Exception) {
            e.printStackTrace()
            Log.i(TAG, "error caused by $e")
            return ""
        }
    }

    private fun getMediaProjection(): MediaProjection? {
        if (resultData == null) {
            Toast.makeText(this, "resultData is null！", Toast.LENGTH_SHORT).show()
        } else {
            try {
                mMediaProjectionManager =
                    getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
                return mMediaProjectionManager.getMediaProjection(Activity.RESULT_OK, resultData!!)
            } catch (e: IllegalStateException) {
                Log.e(TAG, "getMediaProjection: ", e)
                Toast.makeText(this, "ERR: ${e.stackTraceToString()}", Toast.LENGTH_LONG).show()
            } catch (e: NullPointerException) {
                Log.e(TAG, "getMediaProjection: ", e)
            } catch (tr: Throwable) {
                Log.e(TAG, "getMediaProjection: ", tr)
                Toast.makeText(this, "ERR: ${tr.stackTraceToString()}", Toast.LENGTH_LONG).show()
            }
        }
        return null
    }
}