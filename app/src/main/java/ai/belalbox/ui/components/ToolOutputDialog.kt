package ai.belalbox.ui.components

import ai.belalbox.data.clipboard.SafeClipboard
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.WrapText
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import ai.belalbox.theme.ClaudeTerracotta
import ai.belalbox.i18n.L

/**
 * A tool's whole output, for outputs too long to show inside the chat (the card shows the start, see
 * [toolOutputPreview]). Lines are drawn lazily, so only the ones on screen are laid out: even a huge build log or file
 * opens at once and scrolls smoothly.
 */
@Composable
fun ToolOutputDialog(
    title: String,
    output: String,
    sourceLanguage: String? = null,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var wrapLines by remember { mutableStateOf(true) }
    val rows = remember(output) { toolOutputRows(output) }
    val lineCount = remember(output) { countLines(output) }
    val dialogBg = if (sourceLanguage != null) MaterialTheme.colorScheme.surface else ai.belalbox.theme.AppColors.editorBg
    val isLightDialog = dialogBg.luminance() > 0.5f
    val onDialog = if (isLightDialog) Color(0xFF1A1C1E) else Color(0xFFF3F4F6)
    val onDialogMuted = onDialog.copy(alpha = 0.65f)
    val dialogBorder = onDialog.copy(alpha = if (isLightDialog) 0.14f else 0.16f)
    val outputBg = if (sourceLanguage != null) MaterialTheme.colorScheme.surfaceContainer
        else ai.belalbox.theme.AppColors.terminalBg
    val outputIsLight = outputBg.luminance() > 0.5f
    val textColor = if (sourceLanguage != null) MaterialTheme.colorScheme.onSurface
        else if (outputIsLight) Color(0xFF1A1C1E) else ai.belalbox.theme.AppColors.onTerminal(ai.belalbox.theme.AppColors.editorText)
    val panelButtonBg = if (isLightDialog) MaterialTheme.colorScheme.surfaceContainerHigh else ai.belalbox.theme.AppColors.editorPanel
    val type = ai.belalbox.theme.LocalChatType.current
    val style = remember(textColor, type) {
        type?.code?.copy(color = textColor) ?: TextStyle(fontFamily = FontFamily.Monospace, fontSize = 11.sp, lineHeight = 16.sp, color = textColor)
    }
    // without wrapping every row is as wide as the longest one (a monospace font: characters × one character's width)
    val measurer = rememberTextMeasurer()
    val charWidthPx = remember(style, measurer) { measurer.measure("0", style).size.width }
    val longestRow = remember(rows) { rows.maxOfOrNull { it.length } ?: 0 }
    val listState = rememberLazyListState()
    val sourceRows = sourceLanguage?.let { rememberReadRows(rows, longestRow, it, listState) }
    fun rowText(index: Int) = sourceRows?.value?.get(index) ?: AnnotatedString(rows[index])
    val noWrapWidth = with(LocalDensity.current) { (charWidthPx * longestRow).toDp() } + 8.dp
    val horizontalScroll = rememberScrollState()

    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = dialogBg,
            border = BorderStroke(1.dp, dialogBorder),
            modifier = Modifier
                .fillMaxWidth(0.98f)
                .fillMaxHeight(0.9f)
                .padding(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace,
                            color = ClaudeTerracotta,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = L.components.toolOutput.lineCount(lineCount),
                            fontSize = 11.sp,
                            color = onDialogMuted
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    FilterChip(
                        selected = wrapLines,
                        onClick = { wrapLines = !wrapLines },
                        label = { Text(if (wrapLines) L.components.rawPayload.wrapOn else L.components.rawPayload.wrapOff, fontSize = 11.5.sp) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.WrapText,
                                contentDescription = L.components.rawPayload.toggleWrap,
                                modifier = Modifier.size(14.dp)
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = ClaudeTerracotta.copy(alpha = 0.22f),
                            selectedLabelColor = onDialog,
                            selectedLeadingIconColor = ClaudeTerracotta,
                            containerColor = panelButtonBg,
                            labelColor = onDialogMuted
                        ),
                        border = BorderStroke(1.dp, if (wrapLines) ClaudeTerracotta.copy(alpha = 0.6f) else dialogBorder)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = outputBg,
                    border = BorderStroke(0.5.dp, dialogBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    if (wrapLines) {
                        LazyColumn(
                            state = listState,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp)
                        ) {
                            items(rows.size) { i -> Text(text = rowText(i), style = style) }
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp)
                                .horizontalScroll(horizontalScroll)
                        ) {
                            LazyColumn(
                                state = listState,
                                modifier = Modifier
                                    .width(noWrapWidth)
                                    .fillMaxHeight()
                            ) {
                                items(rows.size) { i -> Text(text = rowText(i), style = style, softWrap = false, maxLines = 1) }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            if (SafeClipboard.copy(context, "Tool Output", output)) Toast.makeText(context, L.components.agentToolCallCard.outputCopied, Toast.LENGTH_SHORT).show()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = panelButtonBg,
                            contentColor = onDialog
                        ),
                        border = BorderStroke(0.5.dp, dialogBorder),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ContentCopy,
                            contentDescription = L.common.copy,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(L.components.agentToolCallCard.copyOutput, fontSize = 12.5.sp)
                    }

                    Button(
                        onClick = onDismiss,
                        colors = ButtonDefaults.buttonColors(containerColor = ClaudeTerracotta),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(L.common.close, fontSize = 13.sp, color = Color.White)
                    }
                }
            }
        }
    }
}
