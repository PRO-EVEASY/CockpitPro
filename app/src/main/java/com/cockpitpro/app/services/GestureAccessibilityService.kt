package com.cockpitpro.app.services

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import com.cockpitpro.app.CockpitProApplication
import com.cockpitpro.app.data.GestureAction
import com.cockpitpro.app.data.GestureDirection
import com.cockpitpro.app.data.GestureMapping
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

/**
 * Captures multi-finger swipes along the screen edges (left/right/bottom)
 * and dispatches the action configured for that gesture in the Gestures screen.
 * Edge-only strips are used so normal touches in the middle of other apps
 * are never intercepted.
 */
class GestureAccessibilityService : AccessibilityService() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private var mappings: List<GestureMapping> = emptyList()
    private lateinit var windowManager: WindowManager
    private val overlays = mutableListOf<EdgeGestureView>()

    override fun onServiceConnected() {
        super.onServiceConnected()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        val app = application as CockpitProApplication
        scope.launch {
            app.repository.gestures.collect { mappings = it }
        }

        addEdgeOverlay(Gravity.START, widthDp = 24, heightMatch = true)
        addEdgeOverlay(Gravity.END, widthDp = 24, heightMatch = true)
        addEdgeOverlay(Gravity.BOTTOM, widthDp = 24, heightMatch = false)
    }

    private fun addEdgeOverlay(gravity: Int, widthDp: Int, heightMatch: Boolean) {
        val density = resources.displayMetrics.density
        val px = (widthDp * density).toInt()

        val params = WindowManager.LayoutParams(
            if (heightMatch) px else WindowManager.LayoutParams.MATCH_PARENT,
            if (heightMatch) WindowManager.LayoutParams.MATCH_PARENT else px,
            WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply { this.gravity = gravity }

        val view = EdgeGestureView(this) { fingerCount, direction ->
            handleSwipe(fingerCount, direction)
        }
        overlays += view
        windowManager.addView(view, params)
    }

    private fun handleSwipe(fingerCount: Int, direction: GestureDirection) {
        val mapping = mappings.firstOrNull { it.fingerCount == fingerCount && it.direction == direction }
            ?: return
        when (mapping.action) {
            GestureAction.BACK -> performGlobalAction(GLOBAL_ACTION_BACK)
            GestureAction.HOME -> performGlobalAction(GLOBAL_ACTION_HOME)
            GestureAction.RECENTS -> performGlobalAction(GLOBAL_ACTION_RECENTS)
            GestureAction.OPEN_APP -> mapping.targetPackage?.let { pkg ->
                packageManager.getLaunchIntentForPackage(pkg)?.let { intent ->
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    startActivity(intent)
                }
            }
            GestureAction.NOTHING -> Unit
        }
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) = Unit

    override fun onInterrupt() = Unit

    override fun onDestroy() {
        super.onDestroy()
        overlays.forEach { runCatching { windowManager.removeView(it) } }
        scope.cancel()
    }
}
