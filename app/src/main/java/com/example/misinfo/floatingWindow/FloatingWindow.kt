package com.example.misinfo.floatingWindow

import android.app.Service
import android.content.Context
import android.graphics.PixelFormat
import android.os.Build
import android.util.Log
import android.view.Gravity
import android.view.WindowManager
import androidx.annotation.RequiresApi
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewTreeLifecycleOwner
import androidx.lifecycle.ViewTreeViewModelStoreOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import com.example.compose.md_theme_light_onSecondary
import com.example.compose.md_theme_light_secondary
import com.example.misinfo.R
import com.example.misinfo.utils.isThereAFloatingButton
import kotlin.math.roundToInt

@RequiresApi(Build.VERSION_CODES.S)
//This Class is used in Floating Window Service in order to add a Composable to the current screen
class FloatingWindow(private val context: Context, private val service: FloatingWindowService) {
    private val TAG = "FloatingWindow"
    private val windowManager get() = context.getSystemService(Service.WINDOW_SERVICE) as WindowManager
    private val windowParams = initWindowManagerParams()
    private lateinit var composeView: ComposeView

    private fun initWindowManagerParams(): WindowManager.LayoutParams {
        val paramType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        } else {
            WindowManager.LayoutParams.TYPE_PHONE
        }

        val paramFlags = WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS or
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL or
                WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            0,
            0,
            paramType,
            paramFlags,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.BOTTOM or Gravity.END
        return params
    }

    @OptIn(ExperimentalFoundationApi::class, ExperimentalComposeUiApi::class)
    @RequiresApi(Build.VERSION_CODES.S)
    fun drawFloatingWindow() {
        Log.i(TAG, "drawFloatingWindow")
        isThereAFloatingButton = true
        //Here we create a ComposeView and set its content to the composable
        //we want to draw which is a simple button
        composeView = ComposeView(context)
        composeView.setContent {
            var offsetX by remember { mutableStateOf(0f) }
            var offsetY by remember { mutableStateOf(0f) }
            Box(
                modifier = Modifier
                    //.offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
                    .clip(RoundedCornerShape(10.dp))
                    .width(50.dp)
                    .height(50.dp)
                    .background(md_theme_light_secondary)
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            offsetX -= dragAmount.x
                            offsetY -= dragAmount.y
                            change.consume()
                            setPosition(offsetX.roundToInt(), offsetY.roundToInt())
                        }
                    }
                    .combinedClickable(
                        onClick = {
                            service.takeScreenshot()
                        },
                        onLongClick = { service.deleteServiceNotificationView() }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.screenshot_keyboard_fill0_wght400_grad0_opsz48),
                    contentDescription = "Floating Window Button",
                    tint = md_theme_light_onSecondary

                )
            }
        }

        // Trick The ComposeView into thinking we are tracking lifecycle
        val viewModelStore = ViewModelStore()
        val lifecycleOwner = FloatingWindowLifeCycleOwner()
        lifecycleOwner.performRestore(null)
        lifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_CREATE)
        ViewTreeLifecycleOwner.set(composeView, lifecycleOwner)
        ViewTreeViewModelStoreOwner.set(composeView) { viewModelStore }
        composeView.setViewTreeSavedStateRegistryOwner(lifecycleOwner)
        //here the composable is being drawn over the current screen
        windowManager.addView(composeView, windowParams)
    }

    //this is used with setPosition to drag the view
    private fun updateView() {
        try {
            windowManager.updateViewLayout(composeView, windowParams)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setPosition(x: Int, y: Int) {
        windowParams.x = x
        windowParams.y = y
        updateView()
    }

    fun removeView() {
        windowManager.removeView(composeView)
    }
}