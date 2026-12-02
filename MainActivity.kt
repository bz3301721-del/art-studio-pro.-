package com.artstudiopro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF11131A)
private val Panel = Color(0xFF1B1E28)
private val Accent = Color(0xFF8B7CFF)
private val Muted = Color(0xFF9BA1B3)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ArtStudioApp() }
    }
}

@Composable
fun ArtStudioApp() {
    var isArabic by remember { mutableStateOf(true) }
    var showNewProject by remember { mutableStateOf(false) }
    val title = if (isArabic) "استوديو التصميم الاحترافي" else "Professional Design Studio"

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Ink,
            surface = Panel,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = Ink) {
            CompositionLocalProvider(
                LocalLayoutDirection provides if (isArabic)
                    androidx.compose.ui.unit.LayoutDirection.Rtl
                else androidx.compose.ui.unit.LayoutDirection.Ltr
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Ink)
                        .padding(horizontal = 20.dp, vertical = 18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("ART STUDIO PRO", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                            Text(title, color = Muted, fontSize = 12.sp)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            IconButton(onClick = { isArabic = !isArabic }) {
                                Icon(Icons.Default.Language, contentDescription = "Language", tint = Color.White)
                            }
                            IconButton(onClick = { }) {
                                Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
                            }
                        }
                    }

                    Spacer(Modifier.height(28.dp))
                    Text(
                        if (isArabic) "ابدأ إبداعك" else "Start creating",
                        color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        if (isArabic) "أنشئ تصاميمك وشعاراتك من مكان واحد" else "Create designs and logos in one place",
                        color = Muted, fontSize = 14.sp
                    )
                    Spacer(Modifier.height(20.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth().height(132.dp).clickable { showNewProject = true },
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = Accent)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize().padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(if (isArabic) "مشروع جديد" else "New project", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
                                Text(if (isArabic) "اختر المقاس وابدأ التصميم" else "Choose a size and start designing", color = Color.White.copy(alpha = .85f), fontSize = 12.sp)
                            }
                            Icon(Icons.Default.Add, contentDescription = null, tint = Color.White, modifier = Modifier.size(42.dp))
                        }
                    }

                    Spacer(Modifier.height(26.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(Icons.Default.FolderOpen, contentDescription = null, tint = Accent)
                        Text(if (isArabic) "مشاريعي" else "My projects", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(12.dp))

                    val items = listOf(
                        if (isArabic) "تصميم إعلان" else "Ad design",
                        if (isArabic) "شعار جديد" else "New logo",
                        if (isArabic) "منشور اجتماعي" else "Social post"
                    )
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        items(items) { item ->
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Panel)
                            ) {
                                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                                    Box(
                                        Modifier.fillMaxWidth().height(92.dp)
                                            .background(Color(0xFF292D3B), RoundedCornerShape(10.dp)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(Icons.Default.Brush, contentDescription = null, tint = Accent, modifier = Modifier.size(32.dp))
                                    }
                                    Spacer(Modifier.height(10.dp))
                                    Text(item, color = Color.White, fontWeight = FontWeight.SemiBold)
                                    Text(if (isArabic) "مشروع تجريبي" else "Sample project", color = Muted, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                    Text(
                        if (isArabic) "الإصدار الأولي • سيتم إضافة محرر التصميم في المرحلة التالية" else "Initial release • editor tools arrive in the next phase",
                        color = Muted, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 10.dp)
                    )
                }
            }
        }

        if (showNewProject) {
            NewProjectDialog(
                isArabic = isArabic,
                onDismiss = { showNewProject = false }
            )
        }
    }
}

@Composable
private fun NewProjectDialog(isArabic: Boolean, onDismiss: () -> Unit) {
    var width by remember { mutableStateOf("1080") }
    var height by remember { mutableStateOf("1080") }
    var projectName by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isArabic) "إنشاء مشروع جديد" else "Create new project") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = projectName,
                    onValueChange = { projectName = it },
                    label = { Text(if (isArabic) "اسم المشروع" else "Project name") },
                    singleLine = true
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = width, onValueChange = { width = it.filter(Char::isDigit) }, label = { Text(if (isArabic) "العرض" else "Width") }, modifier = Modifier.weight(1f), singleLine = true)
                    OutlinedTextField(value = height, onValueChange = { height = it.filter(Char::isDigit) }, label = { Text(if (isArabic) "الارتفاع" else "Height") }, modifier = Modifier.weight(1f), singleLine = true)
                }
                Text(if (isArabic) "المقاس بالبكسل" else "Dimensions in pixels", color = Muted, fontSize = 12.sp)
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(if (isArabic) "إنشاء (واجهة أولية)" else "Create (UI preview)")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (isArabic) "إلغاء" else "Cancel")
            }
        },
        containerColor = Panel,
        titleContentColor = Color.White,
        textContentColor = Color.White
    )
}
