package com.mobile.automation.core.engine

import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import com.mobile.automation.core.model.AutomationStep
import com.mobile.automation.core.model.Workflow
import java.util.*

object RecordingEngine {
    private var isRecording = false
    private val recordedSteps = mutableListOf<AutomationStep>()
    private var lastEventTime: Long = 0

    fun startRecording() {
        isRecording = true
        recordedSteps.clear()
        lastEventTime = System.currentTimeMillis()
    }

    fun stopRecording(): Workflow {
        isRecording = false
        return Workflow("recorded_workflow_" + System.currentTimeMillis(), recordedSteps.toList())
    }

    fun onAccessibilityEvent(event: AccessibilityEvent, rootNode: AccessibilityNodeInfo?) {
        if (!isRecording) return

        val currentTime = System.currentTimeMillis()
        val delay = currentTime - lastEventTime
        lastEventTime = currentTime

        when (event.eventType) {
            AccessibilityEvent.TYPE_VIEW_CLICKED -> {
                val node = event.source
                node?.let {
                    val step = AutomationStep(
                        action = "click",
                        resourceId = it.viewIdResourceName,
                        text = it.text?.toString(),
                        delay = delay,
                        bounds = it.getBoundsInScreen()
                    )
                    recordedSteps.add(step)
                }
            }
            AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED -> {
                recordedSteps.add(AutomationStep(action = "wait_ui_change", delay = delay))
            }
        }
    }

    private fun AccessibilityNodeInfo.getBoundsInScreen(): String {
        val rect = android.graphics.Rect()
        this.getBoundsInScreen(rect)
        return "${rect.left},${rect.top},${rect.right},${rect.bottom}"
    }
}
