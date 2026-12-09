package com.lagradost.cloudstream3.desktop.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.lagradost.cloudstream3.desktop.init.PluginFailureState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File

@Composable
fun PluginFailureDialog() {
    val failureReport by PluginFailureState.activeFailure.collectAsState()
    val report = failureReport ?: return
    val coroutineScope = rememberCoroutineScope()

    CloudstreamAlertDialog(
        show = true,
        onDismissRequest = { PluginFailureState.dismiss() },
        title = {
            Text("Eklenti yüklenemedi", fontWeight = FontWeight.Bold)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "'${report.pluginName}' eklentisi iç bir hata yüzünden başlatılamadı:",
                    style = MaterialTheme.typography.bodyMedium,
                )
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                ) {
                    Text(
                        text = report.errorMessage,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.padding(10.dp),
                    )
                }
                Text(
                    text = "Uygulama çökmesin diye devre dışı bırakıldı. Bu eklenti kaldırılsın mı?",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            DesktopButton(
                onClick = {
                    coroutineScope.launch(Dispatchers.IO) {
                        try {
                            val f = report.file
                            val profileId = report.profileId
                            val entry = com.lagradost.cloudstream3.desktop.repo.ProfileExtensionStore.getEntryForJar(f, profileId)
                            val manifest = com.lagradost.cloudstream3.desktop.repo.DesktopRepositoryManager.readPluginManifest(f)
                            val internalName = report.internalName
                                ?: entry?.internalName
                                ?: manifest?.get("internalName")?.toString()?.takeIf { it.isNotBlank() }
                                ?: f.nameWithoutExtension

                            com.lagradost.cloudstream3.desktop.repo.ProfileExtensionStore.clearQuarantineForProfile(f, profileId)
                            com.lagradost.runtime.loader.PluginTrustManager.removeTrusted(f, internalName, manifestName = report.pluginName, profileId = profileId)

                            if (profileId == com.lagradost.common.storage.DesktopDataStore.activeProfileId) {
                                com.lagradost.cloudstream3.desktop.sandbox.SandboxedPluginManager.unloadPlugin(f)
                                com.lagradost.runtime.loader.ExtensionLoader.unloadPlugin(f.absolutePath)
                            }

                            val isCasManaged = com.lagradost.cloudstream3.desktop.repo.ProfileExtensionStore.extractHashFromCasFile(f) != null
                            if (isCasManaged || entry != null) {
                                com.lagradost.cloudstream3.desktop.repo.ProfileExtensionStore.uninstallFromProfile(
                                    profileId = profileId,
                                    internalNames = listOf(internalName),
                                    filePaths = listOf(f),
                                )
                            } else {
                                f.delete()
                                File(f.parentFile, "${f.name}.load_failed").delete()
                                File(f.parentFile, "${f.nameWithoutExtension}.load_failed").delete()
                                File(f.parentFile, "${f.nameWithoutExtension}.d2j_failed").delete()
                                File(f.parentFile, "${f.nameWithoutExtension}-jvm.jar").delete()
                                File(f.parentFile, "${f.nameWithoutExtension}-secure.jar").delete()
                            }

                            if (profileId == com.lagradost.common.storage.DesktopDataStore.activeProfileId) {
                                com.lagradost.runtime.loader.ExtensionLoader.setActiveProfileJars(
                                    com.lagradost.cloudstream3.desktop.repo.ProfileExtensionStore.getActiveExtensionFiles(profileId),
                                )
                                com.lagradost.runtime.loader.ExtensionLoader.filterActiveProviders()
                                com.lagradost.cloudstream3.desktop.repo.ActiveProviderRepository.refreshProviders()
                            }
                            AppToastManager.showSuccess("'${report.pluginName}' kaldırıldı")
                        } catch (t: Throwable) {
                            AppToastManager.showError("Eklenti kaldırılamadı: ${t.message}")
                        }
                    }
                    PluginFailureState.dismiss()
                },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            ) {
                Text("Eklentiyi kaldır")
            }
        },
        dismissButton = {
            DesktopTextButton(onClick = { PluginFailureState.dismiss() }) {
                Text("Kapalı kalsın")
            }
        },
    )
}
