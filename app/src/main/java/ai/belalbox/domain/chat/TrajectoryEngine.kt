package ai.belalbox.domain.chat

import ai.belalbox.data.files.AttachedFiles
import ai.belalbox.data.files.FileKinds
import ai.belalbox.data.media.InlineMediaStore
import ai.belalbox.data.remote.services.AgyModelService
import ai.belalbox.domain.model.ChatAttachment

/** Bind trajectory processing to the current bridge and the app's live model registry. */
class TrajectoryEngine(toolPreviews: Boolean = false) : TrajectoryProcessor(toolPreviews, InlineMediaStore) {
    override fun resolveCloudModel(name: String) = AgyModelService.modelEnumForCloudName(name)
    override fun formatSize(bytes: Long) = FileKinds.formatSize(bytes)
    override fun attachedFiles(text: String, idPrefix: String) = extractAttachedFiles(text, idPrefix)
}

internal fun extractAttachedFiles(text: String, idPrefix: String): List<ChatAttachment> =
    AttachedFiles.extract(text, idPrefix).second
