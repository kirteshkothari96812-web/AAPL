package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BizFlowCyanAccent
import com.example.ui.theme.BizFlowEmailBg
import com.example.ui.theme.BizFlowEmailFg
import com.example.ui.theme.BizFlowInstagramBg
import com.example.ui.theme.BizFlowInstagramFg
import com.example.ui.theme.BizFlowNavyBg
import com.example.ui.theme.BizFlowNavyBorder
import com.example.ui.theme.BizFlowNavySurface
import com.example.ui.theme.BizFlowSubtitleText
import com.example.ui.theme.BizFlowTaglineText
import com.example.ui.theme.BizFlowWhatsAppBg
import com.example.ui.theme.BizFlowWhatsAppFg

@Composable
fun SettingsDialog(
    currentUrl: String,
    productCount: Int,
    isBusy: Boolean,
    scrollToAbout: Boolean = false,
    onDismiss: () -> Unit,
    onSaveAndSync: (String) -> Unit,
    onPushInitialStock: (Boolean) -> Unit,
    onImportJson: (String) -> Unit
) {
    var urlInput by remember(currentUrl) { mutableStateOf(currentUrl) }
    var forceOverwrite by remember { mutableStateOf(false) }
    var showJsonImporter by remember { mutableStateOf(false) }
    var jsonInput by remember { mutableStateOf("") }
    val scrollState = rememberScrollState()

    LaunchedEffect(scrollToAbout) {
        if (scrollToAbout) {
            scrollState.animateScrollTo(scrollState.maxValue)
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Filled.Settings,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        title = {
            Text(
                text = stringResource(R.string.settings_title),
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = urlInput,
                    onValueChange = { urlInput = it },
                    label = { Text(stringResource(R.string.settings_url_label)) },
                    placeholder = { Text(stringResource(R.string.settings_url_placeholder)) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Link,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                    },
                    minLines = 2,
                    maxLines = 4,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("settings_url_input")
                )

                Button(
                    onClick = { onSaveAndSync(urlInput) },
                    enabled = !isBusy,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("settings_save_sync_button")
                ) {
                    Text(stringResource(R.string.settings_save_sync))
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                Text(
                    text = "Manual Sheet Sync",
                    style = MaterialTheme.typography.titleSmall
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Checkbox(
                        checked = forceOverwrite,
                        onCheckedChange = { forceOverwrite = it },
                        modifier = Modifier.testTag("settings_force_overwrite_checkbox")
                    )
                    Text(
                        text = "Force overwrite existing sheet rows",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                OutlinedButton(
                    onClick = { onPushInitialStock(forceOverwrite) },
                    enabled = !isBusy,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("settings_push_initial_button")
                ) {
                    if (isBusy) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    } else {
                        Icon(
                            imageVector = Icons.Filled.CloudUpload,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text("Push Initial Stock ($productCount items)")
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                TextButton(
                    onClick = { showJsonImporter = !showJsonImporter },
                    modifier = Modifier.testTag("settings_toggle_json_import")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Code,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (showJsonImporter) "Hide JSON Catalog Importer"
                        else stringResource(R.string.settings_import_json)
                    )
                }

                AnimatedVisibility(visible = showJsonImporter) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Paste your complete product JSON array (e.g. all 119 items) to update the local catalog before pushing to Google Sheets.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        OutlinedTextField(
                            value = jsonInput,
                            onValueChange = { jsonInput = it },
                            placeholder = { Text("[{\"slNo\":1,\"name\":\"...\",\"hsnCode\":\"\",\"stock\":0,\"price\":100}]") },
                            minLines = 3,
                            maxLines = 5,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("settings_json_input")
                        )
                        Button(
                            onClick = {
                                onImportJson(jsonInput)
                                jsonInput = ""
                                showJsonImporter = false
                            },
                            enabled = jsonInput.isNotBlank() && !isBusy,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("settings_import_json_button")
                        ) {
                            Text("Import JSON Catalog")
                        }
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                // About App & Developer Support Card (BizFlow Studio)
                BizFlowSupportCard()
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("settings_close_button")
            ) {
                Text(stringResource(R.string.settings_close))
            }
        }
    )
}

private const val BIZFLOW_WHATSAPP_URL =
    "https://wa.me/918821081081?text=Hi%20BizFlow%20Studio,%20I%20need%20support%20or%20an%20update%20for%20my%20app"
private const val BIZFLOW_INSTAGRAM_URL = "https://instagram.com/itsyourbizflowstudio"
private const val BIZFLOW_EMAIL_URI = "mailto:itsyourbizflowstudio@gmail.com"

private fun openExternalUri(context: Context, uriString: String) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uriString)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: Exception) {
        Toast.makeText(context, "Unable to open link", Toast.LENGTH_SHORT).show()
    }
}

@Composable
private fun BizFlowSupportCard() {
    val context = LocalContext.current
    val logoResId = remember(context) {
        runCatching {
            context.resources.getIdentifier("img_bizflow_logo", "drawable", context.packageName)
        }.getOrDefault(0)
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("bizflow_support_card"),
        shape = RoundedCornerShape(20.dp),
        color = BizFlowNavyBg,
        border = BorderStroke(1.dp, BizFlowNavyBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Circular Logo Frame (76dp x 76dp) with clean "BF" fallback badge
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(CircleShape)
                    .background(BizFlowNavySurface)
                    .border(1.5.dp, BizFlowCyanAccent.copy(alpha = 0.55f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "BF",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = BizFlowCyanAccent
                    )
                )
                if (logoResId != 0) {
                    Image(
                        painter = painterResource(id = logoResId),
                        contentDescription = stringResource(R.string.bizflow_brand_name),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(R.string.bizflow_brand_name),
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.2.sp
                ),
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = stringResource(R.string.bizflow_subtitle),
                style = MaterialTheme.typography.bodySmall.copy(
                    fontStyle = FontStyle.Italic
                ),
                color = BizFlowSubtitleText,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.bizflow_tagline),
                style = MaterialTheme.typography.bodySmall.copy(
                    lineHeight = 16.sp
                ),
                color = BizFlowTaglineText,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Surface(
                shape = RoundedCornerShape(50),
                color = BizFlowNavySurface,
                border = BorderStroke(1.dp, BizFlowCyanAccent.copy(alpha = 0.35f))
            ) {
                Text(
                    text = stringResource(R.string.bizflow_version_pill),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.3.sp
                    ),
                    color = BizFlowCyanAccent,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 3 compact clickable action buttons
            BizFlowActionButton(
                label = stringResource(R.string.bizflow_action_whatsapp),
                icon = Icons.AutoMirrored.Filled.Chat,
                containerColor = BizFlowWhatsAppBg,
                contentColor = BizFlowWhatsAppFg,
                borderColor = BizFlowWhatsAppFg.copy(alpha = 0.32f),
                onClick = { openExternalUri(context, BIZFLOW_WHATSAPP_URL) },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("bizflow_whatsapp_button")
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BizFlowActionButton(
                    label = stringResource(R.string.bizflow_action_instagram),
                    icon = Icons.Filled.PhotoCamera,
                    containerColor = BizFlowInstagramBg,
                    contentColor = BizFlowInstagramFg,
                    borderColor = BizFlowInstagramFg.copy(alpha = 0.32f),
                    onClick = { openExternalUri(context, BIZFLOW_INSTAGRAM_URL) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("bizflow_instagram_button")
                )
                BizFlowActionButton(
                    label = stringResource(R.string.bizflow_action_email),
                    icon = Icons.Filled.Email,
                    containerColor = BizFlowEmailBg,
                    contentColor = BizFlowEmailFg,
                    borderColor = BizFlowEmailFg.copy(alpha = 0.32f),
                    onClick = { openExternalUri(context, BIZFLOW_EMAIL_URI) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("bizflow_email_button")
                )
            }
        }
    }
}

@Composable
private fun BizFlowActionButton(
    label: String,
    icon: ImageVector,
    containerColor: Color,
    contentColor: Color,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = containerColor,
        contentColor = contentColor,
        border = BorderStroke(1.dp, borderColor),
        modifier = modifier.heightIn(min = 48.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

