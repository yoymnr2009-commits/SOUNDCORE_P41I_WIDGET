package com.yohanan.soundcorep41iwidget

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF54AAFF)
private val Navy = Color(0xFF0B101A)
private val Panel = Color(0xFF111C2B)
private val Muted = Color(0xFF9BAEC5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme(colorScheme = darkColorScheme(primary = Blue, background = Navy, surface = Panel)) { PreviewApp() } }
    }
}

@Composable
private fun PreviewApp() {
    var tab by remember { mutableStateOf(0) }
    var compact by remember { mutableStateOf(false) }
    var dynamic by remember { mutableStateOf(true) }
    var glass by remember { mutableStateOf(true) }
    var preset by remember { mutableStateOf("זכוכית כחולה") }
    var redAt by remember { mutableFloatStateOf(15f) }
    var interval by remember { mutableStateOf("30 שניות") }
    var service by remember { mutableStateOf(true) }
    var scanState by remember { mutableStateOf("מוכן לסריקה") }
    var right by remember { mutableFloatStateOf(82f) }
    var case by remember { mutableFloatStateOf(96f) }
    var left by remember { mutableFloatStateOf(74f) }
    val accent = when (preset) { "יער" -> Color(0xFF39C58B); "בהיר" -> Color(0xFF3978E8); "מינימלי בהיר" -> Color(0xFF9AAFC8); else -> Blue }
    val light = preset == "בהיר" || preset == "מינימלי בהיר"
    val page = if (light) Color(0xFFEAF0F8) else if (preset == "יער") Color(0xFF10231F) else Color(0xFF0D1726)
    val ink = if (light) Color(0xFF17243A) else Color(0xFFF4F7FF)

    Column(Modifier.fillMaxSize().background(Navy)) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp)).background(Color(0xFF182B43)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Bluetooth, null, tint = Blue, modifier = Modifier.size(26.dp))
                }
                Spacer(Modifier.width(11.dp))
                Column {
                    Text("P41i Battery", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("תצוגת ממשק בלבד", color = Muted, fontSize = 11.sp)
                }
            }
            Text("PREVIEW  •  UI", color = Color(0xFF8BD6B0), fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
        Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("21:41", color = Muted, fontSize = 11.sp)
            Text("●  LTE     ▰", color = Muted, fontSize = 11.sp)
        }
        Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 14.dp)) {
            when (tab) {
                0 -> {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Column {
                            Text("Soundcore P41i", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                            Text("מצב הדגמה • לא מחובר", color = Muted, fontSize = 12.sp)
                        }
                        Icon(Icons.Default.Headphones, null, tint = accent, modifier = Modifier.size(32.dp))
                    }
                    Spacer(Modifier.height(16.dp))
                    Surface(color = page, shape = RoundedCornerShape(24.dp), border = androidx.compose.foundation.BorderStroke(1.dp, accent.copy(alpha = .35f))) {
                        Column(Modifier.fillMaxWidth().padding(16.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text("תצוגת ווידג׳ט", color = ink, fontWeight = FontWeight.Bold)
                                Text(if (compact) "קומפקטי" else "מורחב", color = accent, fontSize = 11.sp)
                            }
                            Spacer(Modifier.height(18.dp))
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                                BatteryRing("ימין", right.toInt(), accent, ink)
                                BatteryRing("קייס", case.toInt(), accent, ink, true)
                                BatteryRing("שמאל", left.toInt(), accent, ink)
                            }
                            if (!compact) {
                                Spacer(Modifier.height(16.dp))
                                HorizontalDivider(color = ink.copy(alpha = .12f))
                                Spacer(Modifier.height(10.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Bluetooth, null, tint = accent, modifier = Modifier.size(16.dp))
                                    Spacer(Modifier.width(7.dp))
                                    Text("Soundcore P41i", color = ink, fontSize = 12.sp)
                                    Spacer(Modifier.weight(1f))
                                    Text("מחובר (הדמיה)", color = accent, fontSize = 11.sp)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(14.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("סריקת מכשיר", color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text(scanState, color = Muted, fontSize = 11.sp)
                    }
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { scanState = "הסריקה הושלמה" }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = accent), shape = RoundedCornerShape(14.dp)) {
                        Icon(Icons.Default.Radar, null); Spacer(Modifier.width(8.dp)); Text("התחל סריקה")
                    }
                    Spacer(Modifier.height(14.dp))
                    Surface(color = Panel, shape = RoundedCornerShape(16.dp)) {
                        Column(Modifier.padding(14.dp)) {
                            Text("סימולציית סוללה", color = Color.White, fontWeight = FontWeight.Bold)
                            BatterySlider("אוזנייה ימנית", right) { right = it }
                            BatterySlider("קייס", case) { case = it }
                            BatterySlider("אוזנייה שמאלית", left) { left = it }
                        }
                    }
                }
                1 -> {
                    PageTitle("עיצוב והתאמה אישית", Icons.Default.ColorLens)
                    Text("ערכות עיצוב", color = Color.White, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(9.dp))
                    listOf("Pixel כהה", "זכוכית כחולה", "יער", "מינימלי בהיר", "בהיר").chunked(2).forEach { row ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            row.forEach { name ->
                                Surface(Modifier.weight(1f).padding(bottom = 8.dp).clickable { preset = name }, color = if (preset == name) accent.copy(alpha = .20f) else Panel, shape = RoundedCornerShape(14.dp), border = androidx.compose.foundation.BorderStroke(if (preset == name) 2.dp else 1.dp, if (preset == name) accent else Color(0xFF26364B))) {
                                    Row(Modifier.padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text(name, color = Color.White, fontSize = 12.sp, modifier = Modifier.weight(1f))
                                        if (preset == name) Icon(Icons.Default.Check, null, tint = accent, modifier = Modifier.size(16.dp))
                                    }
                                }
                            }
                            if (row.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("צבעי טבעת", color = Color.White, fontWeight = FontWeight.Bold)
                    ChoiceRow("צבעים דינמיים לפי אחוזי סוללה", dynamic) { dynamic = true }
                    ChoiceRow("צבע קבוע לפי ערכת העיצוב", !dynamic) { dynamic = false }
                    Text("תחילת צבע אדום: ${redAt.toInt()}%", color = Muted, fontSize = 12.sp)
                    Slider(value = redAt, onValueChange = { redAt = it }, valueRange = 5f..40f, colors = SliderDefaults.colors(thumbColor = accent, activeTrackColor = accent))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("אפקט זכוכית וטשטוש", color = Color.White, modifier = Modifier.weight(1f))
                        Switch(glass, { glass = it })
                    }
                    Text("תצוגה מקדימה מתעדכנת עם כל שינוי.", color = Muted, fontSize = 11.sp)
                }
                2 -> {
                    PageTitle("הרשאות ושירותים", Icons.Default.Lock)
                    Surface(color = Color(0xFF172B27), shape = RoundedCornerShape(16.dp)) {
                        Text("זוהי גרסת ממשק בלבד. לא מתבקשות הרשאות Android בשלב הזה.", color = Color(0xFF9CE0BE), modifier = Modifier.padding(14.dp), fontSize = 13.sp)
                    }
                    Spacer(Modifier.height(14.dp))
                    listOf("גישה להתראות" to "Notification Listener", "Bluetooth" to "סריקה וחיבור למכשיר", "התראות" to "POST_NOTIFICATIONS", "שירות ברקע" to "Foreground Service", "גישה למיקום" to "לפי דרישות Android").forEach { (name, detail) ->
                        Surface(color = Panel, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) { Text(name, color = Color.White, fontWeight = FontWeight.SemiBold); Text(detail, color = Muted, fontSize = 11.sp) }
                                Text("לא מחובר", color = Color(0xFFFFC66D), fontSize = 11.sp)
                            }
                        }
                    }
                }
                else -> {
                    PageTitle("הגדרות", Icons.Default.Settings)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) { Text("שירות מעקב ברקע", color = Color.White); Text("הדמיה בלבד — לא מפעיל שירות", color = Muted, fontSize = 11.sp) }
                        Switch(service, { service = it })
                    }
                    Spacer(Modifier.height(18.dp))
                    Text("מרווח רענון", color = Color.White, fontWeight = FontWeight.Bold)
                    listOf("15 שניות", "30 שניות", "60 שניות").forEach { ChoiceRow(it, interval == it) { interval = it } }
                    Spacer(Modifier.height(16.dp))
                    Text("פעולת לחיצה על הווידג׳ט", color = Color.White, fontWeight = FontWeight.Bold)
                    Surface(color = Panel, shape = RoundedCornerShape(14.dp)) {
                        Text("בשלב הזה אין ווידג׳ט מערכת. במימוש המלא נשחזר ונבדוק את מנגנון פתיחת עמוד המכשיר מהגרסה התקינה.", color = Muted, modifier = Modifier.padding(14.dp), fontSize = 12.sp)
                    }
                    Spacer(Modifier.height(14.dp))
                    OutlinedButton(onClick = { preset = "זכוכית כחולה"; compact = false; dynamic = true; glass = true; interval = "30 שניות"; service = true; scanState = "מוכן לסריקה"; right = 82f; case = 96f; left = 74f }, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Default.Refresh, null); Spacer(Modifier.width(8.dp)); Text("איפוס הגדרות הדגמה")
                    }
                    Text("גרסת ממשק 0.1.0 • ללא חיבור לאוזניות", color = Muted, fontSize = 11.sp)
                }
            }
        }
        NavigationBar(containerColor = Color(0xFF101927), contentColor = Color.White) {
            NavigationBarItem(selected = tab == 0, onClick = { tab = 0 }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("ראשי") })
            NavigationBarItem(selected = tab == 1, onClick = { tab = 1 }, icon = { Icon(Icons.Default.ColorLens, null) }, label = { Text("עיצוב") })
            NavigationBarItem(selected = tab == 2, onClick = { tab = 2 }, icon = { Icon(Icons.Default.Lock, null) }, label = { Text("הרשאות") })
            NavigationBarItem(selected = tab == 3, onClick = { tab = 3 }, icon = { Icon(Icons.Default.Settings, null) }, label = { Text("הגדרות") })
        }
    }
}

@Composable
private fun BatteryRing(label: String, value: Int, accent: Color, ink: Color, charging: Boolean = false) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(78.dp).border(5.dp, accent.copy(alpha = .24f), CircleShape).padding(5.dp).border(5.dp, accent, CircleShape), contentAlignment = Alignment.Center) {
            Text("$value%", color = ink, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        }
        Spacer(Modifier.height(7.dp))
        Text(label, color = ink, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        if (charging) Text("⚡ בטעינה", color = accent, fontSize = 10.sp)
    }
}

@Composable
private fun BatterySlider(label: String, value: Float, onValue: (Float) -> Unit) {
    Column(Modifier.padding(top = 10.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, color = Muted, fontSize = 11.sp)
            Text("${value.toInt()}%", color = Color.White, fontSize = 11.sp)
        }
        Slider(value = value, onValueChange = onValue, valueRange = 0f..100f)
    }
}

@Composable
private fun PageTitle(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 18.dp)) {
        Icon(icon, null, tint = Blue); Spacer(Modifier.width(9.dp)); Text(title, color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ChoiceRow(title: String, selected: Boolean, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable(onClick = onClick).padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        RadioButton(selected, onClick, colors = RadioButtonDefaults.colors(selectedColor = Blue))
        Text(title, color = Color.White, fontSize = 13.sp)
    }
}
