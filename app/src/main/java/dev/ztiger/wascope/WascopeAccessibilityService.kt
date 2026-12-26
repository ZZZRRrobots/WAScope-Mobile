package dev.ztiger.wascope

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.util.Log

/**
 * First milestone only detects whether WhatsApp becomes the foreground app.
 *
 * It deliberately does not retrieve the accessibility window tree or inspect
 * chat names, message text, notifications, or other personal content.
 */
class WascopeAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return

        val packageName = event.packageName?.toString() ?: return
        val isWhatsApp = packageName == WHATSAPP_PACKAGE

        if (isWhatsApp != whatsappWasForeground) {
            whatsappWasForeground = isWhatsApp
            Log.i(TAG, if (isWhatsApp) "WhatsApp opened" else "WhatsApp closed or backgrounded")
        }
    }

    override fun onInterrupt() {
        // No ongoing feedback operation to interrupt in this prototype.
    }

    companion object {
        private const val TAG = "WAScope"
        private const val WHATSAPP_PACKAGE = "com.whatsapp"

        @Volatile
        private var whatsappWasForeground = false
    }
}
