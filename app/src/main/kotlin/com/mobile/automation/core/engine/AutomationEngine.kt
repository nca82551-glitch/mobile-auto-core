package com.mobile.automation.core.engine

import android.view.accessibility.AccessibilityNodeInfo
import com.mobile.automation.core.model.AutomationStep
import com.mobile.automation.core.model.Workflow
import com.mobile.automation.core.service.AutomationAccessibilityService
import kotlinx.coroutines.*

object AutomationEngine {
    private var isRunning = false
    private var currentUIContext: AccessibilityNodeInfo? = null
    private var scope = CoroutineScope(Dispatchers.Main + Job())

    fun updateUIContext(rootNode: AccessibilityNodeInfo?) {
        currentUIContext = rootNode
    }

    fun startWorkflow(workflow: Workflow) {
        if (isRunning) return
        isRunning = true
        scope.launch {
            for (step in workflow.steps) {
                if (!isRunning) break
                executeStep(step)
                delay(step.delay + BehaviorEngine.getRandomDelay())
            }
            isRunning = false
        }
    }

    fun stopWorkflow() {
        isRunning = false
    }

    private suspend fun executeStep(step: AutomationStep) {
        when (step.action) {
            "click" -> {
                val node = findNode(step)
                if (node != null) {
                    AutomationAccessibilityService.instance?.performClick(node)
                } else {
                    SelfRepair.onActionFailed(step)
                }
            }
            "wait_ui_change" -> {
                delay(2000)
            }
        }
    }

    private fun findNode(step: AutomationStep): AccessibilityNodeInfo? {
        val root = currentUIContext ?: return null
        
        // Tìm theo Resource ID
        step.resourceId?.let { id ->
            val nodes = root.findAccessibilityNodeInfosByViewId(id)
            if (nodes.isNotEmpty()) return nodes[0]
        }

        // Tìm theo Text
        step.text?.let { text ->
            val nodes = root.findAccessibilityNodeInfosByText(text)
            if (nodes.isNotEmpty()) return nodes[0]
        }

        // Nếu không tìm thấy, sử dụng Vision Engine hoặc Learning Engine
        return VisionEngine.findNodeByBounds(step.bounds)
    }
}
