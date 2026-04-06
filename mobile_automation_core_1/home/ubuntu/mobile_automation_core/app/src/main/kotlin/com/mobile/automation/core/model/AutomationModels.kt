package com.mobile.automation.core.model

data class AutomationStep(
    val action: String,
    val resourceId: String? = null,
    val text: String? = null,
    val delay: Long = 1000,
    val bounds: String? = null,
    val confidence: Float = 1.0f
)

data class Workflow(
    val name: String,
    val steps: List<AutomationStep>
)
