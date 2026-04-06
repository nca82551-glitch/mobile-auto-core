package com.mobile.automation.core.engine

import com.mobile.automation.core.model.AutomationStep
import java.util.concurrent.ConcurrentHashMap

object LearningEngine {

    // Stores confidence score for UI elements based on their unique identifier (e.g., resourceId + text + bounds)
    private val uiElementConfidence = ConcurrentHashMap<String, Float>()

    // Stores historical interaction data for adaptive learning
    private val interactionHistory = ConcurrentHashMap<String, MutableList<Boolean>>() // Key: UI element identifier, Value: List of success/failure

    fun updateConfidence(step: AutomationStep, success: Boolean) {
        val identifier = getStepIdentifier(step)
        val history = interactionHistory.getOrPut(identifier) { mutableListOf() }
        history.add(success)

        // Simple confidence calculation: success rate
        val successCount = history.count { it }
        val totalCount = history.size
        val confidence = if (totalCount > 0) successCount.toFloat() / totalCount else 1.0f
        uiElementConfidence[identifier] = confidence
    }

    fun getConfidence(step: AutomationStep): Float {
        val identifier = getStepIdentifier(step)
        return uiElementConfidence[identifier] ?: 1.0f
    }

    fun autoAdjustClickPosition(step: AutomationStep): Pair<Float, Float>? {
        // In a real scenario, this would involve analyzing past click positions
        // and adjusting based on success/failure rates, potentially using machine learning.
        // For now, it's a placeholder.
        return null
    }

    private fun getStepIdentifier(step: AutomationStep): String {
        return "${step.resourceId ?: ""}_${step.text ?: ""}_${step.bounds ?: ""}"
    }

    fun resetLearningCache() {
        uiElementConfidence.clear()
        interactionHistory.clear()
    }
}
