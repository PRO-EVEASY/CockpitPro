package com.cockpitpro.app.services

import android.content.Context
import android.view.MotionEvent
import android.view.View
import com.cockpitpro.app.data.GestureDirection
import kotlin.math.abs

/**
 * Transparent touch surface placed over a screen edge. Tracks the peak
 * simultaneous pointer count and the dominant swipe direction, then reports
 * the result once all pointers are lifted.
 */
class EdgeGestureView(
    context: Context,
    private val onSwipe: (fingerCount: Int, direction: GestureDirection) -> Unit
) : View(context) {

    private var maxPointers = 0
    private var startX = 0f
    private var startY = 0f

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                maxPointers = 1
                startX = event.getX(0)
                startY = event.getY(0)
            }
            MotionEvent.ACTION_POINTER_DOWN -> {
                maxPointers = maxOf(maxPointers, event.pointerCount)
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP -> {
                if (event.actionMasked == MotionEvent.ACTION_UP) {
                    val dx = event.getX(0) - startX
                    val dy = event.getY(0) - startY
                    val direction = when {
                        abs(dx) > abs(dy) && dx >= 0 -> GestureDirection.RIGHT
                        abs(dx) > abs(dy) && dx < 0 -> GestureDirection.LEFT
                        dy >= 0 -> GestureDirection.DOWN
                        else -> GestureDirection.UP
                    }
                    val distance = maxOf(abs(dx), abs(dy))
                    if (maxPointers in 1..4 && distance > SWIPE_THRESHOLD_PX) {
                        onSwipe(maxPointers, direction)
                    }
                    maxPointers = 0
                }
            }
        }
        return true
    }

    companion object {
        private const val SWIPE_THRESHOLD_PX = 60
    }
}
