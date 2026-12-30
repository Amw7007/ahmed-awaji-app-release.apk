package com.awaji.microg

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

class AwajiAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Guided setup accessibility hook
    }

    override fun onInterrupt() {
        // Accessibility service interrupted
    }
}
