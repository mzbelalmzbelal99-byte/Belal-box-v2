package ai.belalbox.data.files

import android.net.Uri
import androidx.core.content.FileProvider
import ai.belalbox.data.miniapps.MiniAppSigning

/**
 * Belal Box v2's FileProvider. It tells other apps that *.agapp files are mini app packages, so a package sent through
 * WhatsApp / Telegram / email keeps that type and tapping it on the other phone opens Belal Box v2's installer
 * (Android doesn't know the extension, so plain FileProvider would say application/octet-stream).
 */
class BelalBoxFileProvider : FileProvider() {
    override fun getType(uri: Uri): String? =
        if (uri.path?.endsWith(".agapp", ignoreCase = true) == true) MiniAppSigning.MIME else super.getType(uri)

    override fun getTypeAnonymous(uri: Uri): String? =
        if (uri.path?.endsWith(".agapp", ignoreCase = true) == true) MiniAppSigning.MIME else super.getTypeAnonymous(uri)
}
