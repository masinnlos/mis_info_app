package com.example.misinfo

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.app.ActivityCompat
import androidx.navigation.compose.rememberNavController
import com.example.misinfo.floatingWindow.FloatingWindowService
import com.example.misinfo.ui.theme.MisInfoTheme
import com.example.misinfo.view.components.MisInfoTopBar
import com.slaviboy.composeunits.initSize



class MainActivity : ComponentActivity() {
    private val TAG = "MainActivity"
    private lateinit var requestMediaProjectionLauncher: ActivityResultLauncher<Intent>


    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initSize()
        setContent {
            MisInfoTheme(true) {
                val navController = rememberNavController()
                //Scaffold is like a container to hold the topappbar and navigate the content of the app
                Scaffold(
                    topBar = { MisInfoTopBar(navController) }
                ) {
                    //we call Navigation function here, so it will redirect to its startNavigation
                    //which is ChooseTypeScreen
                    Navigation(navController, this, Modifier.padding(it))
                }
            }
        }
        //Check permissions for using storage in order to save images and get local images
        ActivityCompat.requestPermissions(
            this,
            arrayOf(
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
            ),
            PackageManager.PERMISSION_GRANTED
        )

        //This is for using mediaProjection API in order to take a screenshot while using Floating Window Mode
        requestMediaProjectionLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
                if (it.resultCode == Activity.RESULT_OK && it.data != null) {
                    startRecordingService(it.resultCode, it.data!!)
                } else {
                    Toast.makeText(this, "There is not permission", Toast.LENGTH_SHORT).show()
                }
            }
    }



    private fun startRecordingService(resultCode: Int, data: Intent) {
        val intent: Intent = FloatingWindowService.newIntent(this, resultCode, data)
        startService(intent)
    }

    fun startServerFromComposable(context: Context) {
        startServer(context)
    }

    //This function start the service responsible for drawing
    // a floating window and taking screenshots
    private fun startServer(context: Context) {
        Log.i(TAG, "Asking for permission")
        ActivityCompat.requestPermissions(
            this,
            arrayOf(
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
                Manifest.permission.READ_EXTERNAL_STORAGE
            ),
            PackageManager.PERMISSION_GRANTED
        )
        //Check Display over other apps permission
        if (Settings.canDrawOverlays(context)) {
            Log.i(TAG, "Settings.canDrawOverlays(context")
            val mediaProjectionManager =
                getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
            requestMediaProjectionLauncher.launch(
                mediaProjectionManager.createScreenCaptureIntent()
            )
        } else {
            Toast.makeText(context, "Display over other apps", Toast.LENGTH_LONG).show()
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:${context.packageName}")
            )
            context.startActivity(intent)
        }
    }
}