package com.monsa.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF24352F)
private val Green = Color(0xFF28745B)
private val Paper = Color(0xFFF7F8F5)
private val Muted = Color(0xFF77847D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MonSaApp() }
    }
}

enum class Page(val title: String) {
    HOME("ပင်မ"), WRITE("စာရေးရန်"), FONTS("ဖောင့်မျှဝေ"), NOTES("မှတ်စု"),
    CALENDAR("မွန်ပြက္ခဒိန်"), PROFILE("ကိုယ်ရေး")
}

@Composable
fun MonSaApp() {
    var page by remember { mutableStateOf(Page.HOME) }
    var notes by remember { mutableStateOf(listOf("မွန်စာပေကို ထိန်းသိမ်းကြမယ်")) }
    var draft by remember { mutableStateOf("") }
    var profile by remember { mutableStateOf("ကျွန်ုပ်") }

    MaterialTheme(colorScheme = lightColorScheme(
        primary = Green, background = Paper, surface = Color.White,
        onPrimary = Color.White, onBackground = Ink, onSurface = Ink
    )) {
        Scaffold(
            containerColor = Paper,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    val destinations = listOf(Page.HOME, Page.WRITE, Page.NOTES, Page.CALENDAR, Page.PROFILE)
                    destinations.forEach { destination ->
                        NavigationBarItem(
                            selected = page == destination,
                            onClick = { page = destination },
                            icon = {
                                Icon(when(destination) {
                                    Page.HOME -> Icons.Default.Home
                                    Page.WRITE -> Icons.Default.Edit
                                    Page.NOTES -> Icons.Default.StickyNote2
                                    Page.CALENDAR -> Icons.Default.CalendarMonth
                                    else -> Icons.Default.Person
                                }, contentDescription = destination.title)
                            },
                            label = { Text(destination.title, fontSize = 10.sp) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                when(page) {
                    Page.HOME -> HomeScreen(
                        onWrite = { page = Page.WRITE },
                        onFonts = { page = Page.FONTS },
                        onNotes = { page = Page.NOTES },
                        onCalendar = { page = Page.CALENDAR }
                    )
                    Page.WRITE -> WriteScreen(draft, { draft = it }, {
                        if (draft.isNotBlank()) { notes = listOf(draft) + notes; draft = ""; page = Page.NOTES }
                    })
                    Page.FONTS -> FontsScreen()
                    Page.NOTES -> NotesScreen(notes)
                    Page.CALENDAR -> CalendarScreen()
                    Page.PROFILE -> ProfileScreen(profile) { profile = it }
                }
            }
        }
    }
}

@Composable
fun Header(subtitle: String = "မွန်စာပေနှင့် ကိုယ်ပိုင်မှတ်တမ်း") {
    Column(Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 22.dp)) {
        Text("မွန်စာ", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Green)
        Spacer(Modifier.height(4.dp))
        Text(subtitle, color = Muted, fontSize = 13.sp)
    }
}

@Composable
fun HomeScreen(onWrite:()->Unit, onFonts:()->Unit, onNotes:()->Unit, onCalendar:()->Unit) {
    LazyColumn(contentPadding = PaddingValues(bottom = 24.dp)) {
        item {
            Header()
            Column(Modifier.padding(horizontal = 18.dp).fillMaxWidth()
                .background(Green, RoundedCornerShape(24.dp)).padding(22.dp)) {
                Text("မင်္ဂလာပါ", color = Color.White.copy(alpha=.8f), fontSize = 14.sp)
                Text("မွန်စာဖြင့်\nကိုယ့်အကြောင်းကိုယ် ရေးသားပါ။", color = Color.White,
                    fontSize = 23.sp, fontWeight = FontWeight.Bold, lineHeight = 32.sp)
                Spacer(Modifier.height(18.dp))
                Button(onClick=onWrite, colors=ButtonDefaults.buttonColors(containerColor=Color.White, contentColor=Green)) {
                    Icon(Icons.Default.Edit, null); Spacer(Modifier.width(7.dp)); Text("စာစရေးမယ်")
                }
            }
            Text("လုပ်ဆောင်ချက်များ", Modifier.padding(start=22.dp, top=25.dp, bottom=12.dp),
                fontWeight=FontWeight.Bold, fontSize=18.sp)
        }
        item {
            Column(Modifier.padding(horizontal=18.dp)) {
                Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                    FeatureCard("စာရေးသားရန်", "ကိုယ်ပိုင်စာများ ရေးပါ", Icons.Default.Edit, Modifier.weight(1f), onWrite)
                    FeatureCard("ဖောင့်မျှဝေ", "ဖောင့်များ စုစည်းပါ", Icons.Default.FontDownload, Modifier.weight(1f), onFonts)
                }
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement=Arrangement.spacedBy(12.dp)) {
                    FeatureCard("မှတ်စုများ", "အတွေးများ မှတ်သားပါ", Icons.Default.StickyNote2, Modifier.weight(1f), onNotes)
                    FeatureCard("မွန်ပြက္ခဒိန်", "မွန်ရက်စွဲများ", Icons.Default.CalendarMonth, Modifier.weight(1f), onCalendar)
                }
            }
        }
        item {
            Text("ဘာသာစကား  •  မြန်မာ / မွန်", Modifier.padding(22.dp), color=Muted, fontSize=12.sp)
        }
    }
}

@Composable
fun FeatureCard(title:String, desc:String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier:Modifier, click:()->Unit) {
    Card(modifier.clickable { click() }, shape=RoundedCornerShape(18.dp), colors=CardDefaults.cardColors(containerColor=Color.White)) {
        Column(Modifier.padding(16.dp).height(112.dp), verticalArrangement=Arrangement.SpaceBetween) {
            Icon(icon, null, tint=Green, modifier=Modifier.size(25.dp))
            Column {
                Text(title, fontWeight=FontWeight.SemiBold, fontSize=14.sp)
                Text(desc, color=Muted, fontSize=11.sp)
            }
        }
    }
}

@Composable
fun ScreenTitle(title:String, desc:String) {
    Column(Modifier.padding(horizontal=22.dp, vertical=22.dp)) {
        Text(title, fontSize=25.sp, fontWeight=FontWeight.Bold, color=Ink)
        Spacer(Modifier.height(5.dp)); Text(desc, color=Muted, fontSize=13.sp)
    }
}

@Composable
fun WriteScreen(draft:String, onDraft:(String)->Unit, save:()->Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        ScreenTitle("စာရေးသားရန်", "ကိုယ်ပိုင်စာတစ်ပုဒ် စတင်ရေးသားပါ")
        OutlinedTextField(value=draft, onValueChange=onDraft, modifier=Modifier.fillMaxSize().weight(1f),
            placeholder={ Text("ဒီနေရာမှာ စာရေးပါ...") }, shape=RoundedCornerShape(18.dp))
        Spacer(Modifier.height(12.dp))
        Button(onClick=save, modifier=Modifier.fillMaxWidth(), shape=RoundedCornerShape(14.dp)) {
            Icon(Icons.Default.Save, null); Spacer(Modifier.width(8.dp)); Text("မှတ်စုအဖြစ် သိမ်းမယ်")
        }
    }
}

@Composable
fun FontsScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        ScreenTitle("ဖောင့်မျှဝေခြင်း", "မွန်နှင့် မြန်မာဖောင့်များအတွက် နေရာ")
        Card(shape=RoundedCornerShape(18.dp), colors=CardDefaults.cardColors(containerColor=Color.White)) {
            Column(Modifier.padding(18.dp)) {
                Icon(Icons.Default.FontDownload, null, tint=Green, modifier=Modifier.size(32.dp))
                Spacer(Modifier.height(12.dp))
                Text("ဖောင့်စာကြည့်တိုက်", fontWeight=FontWeight.Bold, fontSize=18.sp)
                Text("နောက်အဆင့်တွင် ဖောင့်ဖိုင် (.ttf / .otf) ရွေးချယ်ခြင်း၊ preview ကြည့်ခြင်းနှင့် မျှဝေခြင်းကို ချိတ်ဆက်ပါမည်။",
                    color=Muted, fontSize=13.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("ဖောင့်အသုံးပြုမှုအတွက် မူပိုင်ခွင့်ခွင့်ပြုချက်ကို စစ်ဆေးပါ။", color=Muted, fontSize=12.sp)
    }
}

@Composable
fun NotesScreen(notes:List<String>) {
    Column(Modifier.fillMaxSize()) {
        ScreenTitle("မှတ်စုများ", "သိမ်းဆည်းထားသော စာများ")
        if(notes.isEmpty()) Text("မှတ်စုမရှိသေးပါ။", Modifier.padding(22.dp), color=Muted)
        LazyColumn(contentPadding=PaddingValues(horizontal=18.dp), verticalArrangement=Arrangement.spacedBy(10.dp)) {
            items(notes) { note ->
                Card(shape=RoundedCornerShape(16.dp), colors=CardDefaults.cardColors(containerColor=Color.White)) {
                    Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment=Alignment.CenterVertically) {
                        Icon(Icons.Default.Description, null, tint=Green)
                        Spacer(Modifier.width(12.dp)); Text(note, fontSize=14.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun CalendarScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        ScreenTitle("မွန်ပြက္ခဒိန်", "မွန်ရိုးရာရက်စွဲနှင့် နေ့ထူးနေ့မြတ်များ")
        Card(shape=RoundedCornerShape(18.dp), colors=CardDefaults.cardColors(containerColor=Color.White)) {
            Column(Modifier.padding(18.dp)) {
                Icon(Icons.Default.CalendarMonth, null, tint=Green, modifier=Modifier.size(34.dp))
                Spacer(Modifier.height(12.dp))
                Text("မွန်ပြက္ခဒိန်ဒေတာ လိုအပ်နေပါသည်", fontWeight=FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text("မှန်ကန်သော မွန်လ၊ မွန်နှစ်၊ ရက်စွဲနှင့် ပွဲတော်နေ့များကို ထည့်သွင်းရန် ယုံကြည်စိတ်ချရသော ပြက္ခဒိန်အချက်အလက်ကို အတည်ပြုပြီးမှ ချိတ်ဆက်ပါမည်။",
                    color=Muted, fontSize=13.sp)
            }
        }
    }
}

@Composable
fun ProfileScreen(name:String, onName:(String)->Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        ScreenTitle("ကိုယ်ရေးအချက်အလက်", "ကိုယ်ပိုင်အကောင့်အချက်အလက်")
        OutlinedTextField(value=name, onValueChange=onName, label={Text("အမည်")}, modifier=Modifier.fillMaxWidth(),
            shape=RoundedCornerShape(14.dp), singleLine=true)
        Spacer(Modifier.height(8.dp))
        Text("ဒီအစမ်းဗားရှင်းမှာ အမည်ကို စာမျက်နှာအတွင်းသာ ပြောင်းလဲနိုင်ပါသည်။", color=Muted, fontSize=12.sp)
    }
}
