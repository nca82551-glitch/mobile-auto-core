package com.mobile.automation.core.ui

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.mobile.automation.core.R
import com.mobile.automation.core.engine.AutomationEngine
import com.mobile.automation.core.engine.RecordingEngine
import com.mobile.automation.core.model.Workflow
import com.mobile.automation.core.service.AutomationAccessibilityService
import com.mobile.automation.core.service.AutomationForegroundService

class DashboardActivity : AppCompatActivity() {

    private lateinit var accessibilitySwitch: Switch
    private lateinit var recordingSwitch: Switch
    private lateinit var startAutomationButton: Button
    private lateinit var stopAutomationButton: Button
    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        accessibilitySwitch = findViewById(R.id.accessibilitySwitch)
        recordingSwitch = findViewById(R.id.recordingSwitch)
        startAutomationButton = findViewById(R.id.startAutomationButton)
        stopAutomationButton = findViewById(R.id.stopAutomationButton)
        statusTextView = findViewById(R.id.statusTextView)

        accessibilitySwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                if (!isAccessibilityServiceEnabled()) {
                    startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                }
            } else {
                // User wants to disable, but they have to do it manually from settings
                // We can only guide them there.
                if (isAccessibilityServiceEnabled()) {
                    startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                }
            }
        }

        recordingSwitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                RecordingEngine.startRecording()
                statusTextView.text = "Recording..."
            } else {
                val workflow = RecordingEngine.stopRecording()
                // Save workflow or display it
                statusTextView.text = "Recording stopped. Workflow: 
${workflow.name}"
                // For demonstration, let's immediately start this workflow
                AutomationEngine.startWorkflow(workflow)
            }
        }

        startAutomationButton.setOnClickListener { 
            // Example: Start a dummy workflow if not recording
            if (!recordingSwitch.isChecked) {
                val dummyWorkflow = Workflow("dummy_workflow", listOf())
                AutomationEngine.startWorkflow(dummyWorkflow)
                statusTextView.text = "Automation started with dummy workflow."
            }
        }

        stopAutomationButton.setOnClickListener { 
            AutomationEngine.stopWorkflow()
            statusTextView.text = "Automation stopped."
        }

        // Start foreground service to keep app alive
        val serviceIntent = Intent(this, AutomationForegroundService::class.java)
        startService(serviceIntent)
    }

    override fun onResume() {
        super.onResume()
        accessibilitySwitch.isChecked = isAccessibilityServiceEnabled()
    }

    private fun isAccessibilityServiceEnabled(): Boolean {
        val accessibilityManager = getSystemService(ACCESSIBILITY_SERVICE) as android.accessibilityservice.AccessibilityManager
        val enabledServices = accessibilityManager.getEnabledAccessibilityServiceList(android.accessibilityservice.AccessibilityServiceInfo.FEEDBACK_GENERIC)
        for (service in enabledServices) {
            if (service.resolveInfo.serviceInfo.name == AutomationAccessibilityService::class.java.name) {
                return true
            }
        }
        return false
    }
}
