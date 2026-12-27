package ai.belalbox.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import ai.belalbox.data.receiver.TermuxOpenReceiver as CoreOpenReceiver

/**
 * Direct ai.belalbox.app.TermuxOpenReceiver implementation for shell scripts
 * (e.g., xdg-open, termux-open) targeting explicit component ai.belalbox.app.TermuxOpenReceiver.
 */
class TermuxOpenReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent == null) return
        CoreOpenReceiver.handleOpen(context, intent)
    }
}
