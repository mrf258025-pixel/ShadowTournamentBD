package com.shadowtournamentbd.app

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

private val Bg = Color(0xFF090711)
private val Panel = Color(0xFF171323)
private val Purple = Color(0xFF9B35FF)
private val Gold = Color(0xFFFFD400)
private val Muted = Color(0xFFB8B1C8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ShadowApp() }
    }
}

data class Tournament(val title: String, val subtitle: String, val slots: String, val mode: String)

@Composable
fun ShadowApp() {
    var tab by remember { mutableStateOf("Home") }
    var selected by remember { mutableStateOf<Tournament?>(null) }
    val events = listOf(
        Tournament("BR MATCH", "Battle Royale • Solo / Duo / Squad", "100 slots", "BR"),
        Tournament("CLASH SQUAD", "CS Tournament • Squad", "64 slots", "CS"),
        Tournament("KATANA VS KATANA", "Special melee-style event", "32 slots", "Special"),
        Tournament("2V2 CLASH", "Duo Tournament", "32 slots", "Duo")
    )
    MaterialTheme(colorScheme = darkColorScheme(primary=Purple, background=Bg, surface=Panel)) {
        Scaffold(containerColor=Bg, bottomBar={
            NavigationBar(containerColor=Panel) {
                listOf("Home","Tournaments","Wallet","Profile").forEach { label ->
                    NavigationBarItem(selected=tab==label, onClick={tab=label},
                        icon={ Icon(when(label) {"Home"->Icons.Default.Home;"Tournaments"->Icons.Default.EmojiEvents;"Wallet"->Icons.Default.AccountBalanceWallet;else->Icons.Default.Person}, label) },
                        label={Text(label)}, colors=NavigationBarItemDefaults.colors(selectedIconColor=Purple,selectedTextColor=Purple))
                }
            }
        }) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                Header()
                when(tab) {
                    "Home" -> Home(events) { selected=it }
                    "Tournaments" -> Home(events) { selected=it }
                    "Wallet" -> WalletScreen()
                    else -> ProfileScreen()
                }
            }
        }
        selected?.let { TournamentDialog(it, onDismiss={selected=null}) }
    }
}

@Composable fun Header() {
    Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment=Alignment.CenterVertically) {
        Text("🔥", fontSize=30.sp)
        Column(Modifier.weight(1f).padding(start=8.dp)) {
            Text("SHADOW TOURNAMENT BD", fontWeight=FontWeight.Black, color=Color.White, fontSize=18.sp)
            Text("FREE FIRE BANGLADESH", color=Gold, fontSize=11.sp)
        }
        Icon(Icons.Default.Notifications, contentDescription="Notifications", tint=Color.White)
    }
}

@Composable fun Home(events: List<Tournament>, join:(Tournament)->Unit) {
    LazyColumn(contentPadding=PaddingValues(16.dp), verticalArrangement=Arrangement.spacedBy(14.dp)) {
        item {
            Card(colors=CardDefaults.cardColors(containerColor=Purple), shape=RoundedCornerShape(20.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Text("FREE FIRE", fontSize=27.sp, fontWeight=FontWeight.Black, color=Color.White)
                    Text("BANGLADESH TOURNAMENT", fontSize=20.sp, fontWeight=FontWeight.Bold, color=Gold)
                    Text("PLAY • COMPETE • HAVE FUN", color=Color.White, modifier=Modifier.padding(top=8.dp))
                    Text("Solo   •   Duo   •   Squad", color=Color.White, fontWeight=FontWeight.Bold, modifier=Modifier.padding(top=12.dp))
                }
            }
        }
        item { Text("MATCH CATEGORIES", color=Color.White, fontWeight=FontWeight.Bold, fontSize=18.sp) }
        item {
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                ModeTile("Solo","1 Player",Modifier.weight(1f))
                ModeTile("Duo","2 Players",Modifier.weight(1f))
                ModeTile("Squad","4 Players",Modifier.weight(1f))
            }
        }
        item { Text("UPCOMING TOURNAMENTS", color=Color.White, fontWeight=FontWeight.Bold, fontSize=18.sp) }
        items(events) { event ->
            Card(colors=CardDefaults.cardColors(containerColor=Panel), shape=RoundedCornerShape(18.dp), modifier=Modifier.fillMaxWidth().clickable { join(event) }) {
                Column(Modifier.padding(16.dp)) {
                    Text(event.title, color=Gold, fontWeight=FontWeight.ExtraBold, fontSize=20.sp)
                    Text(event.subtitle, color=Muted, modifier=Modifier.padding(top=4.dp))
                    Row(Modifier.fillMaxWidth().padding(top=12.dp), verticalAlignment=Alignment.CenterVertically) {
                        Text(event.slots, color=Color.White, modifier=Modifier.weight(1f))
                        Button(onClick={join(event)}, colors=ButtonDefaults.buttonColors(containerColor=Purple)) { Text("Details / Join") }
                    }
                }
            }
        }
        item { Text("Private and public tournaments • Multiple rounds • Results", color=Muted, fontSize=12.sp) }
    }
}

@Composable fun ModeTile(title:String, sub:String, modifier:Modifier=Modifier) {
    Card(modifier, colors=CardDefaults.cardColors(containerColor=Panel), shape=RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(12.dp), horizontalAlignment=Alignment.CenterHorizontally) {
            Text("🏆", fontSize=22.sp); Text(title,color=Gold,fontWeight=FontWeight.Bold); Text(sub,color=Muted,fontSize=11.sp)
        }
    }
}

@Composable fun WalletScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
        Text("WALLET", color=Gold, fontWeight=FontWeight.Bold, fontSize=24.sp)
        Card(colors=CardDefaults.cardColors(containerColor=Panel)) { Column(Modifier.padding(18.dp)) {
            Text("Balance",color=Muted); Text("৳ 0.00",color=Color.White,fontSize=30.sp,fontWeight=FontWeight.Bold)
            Text("Demo balance — transactions are not enabled",color=Muted,fontSize=12.sp)
        }}
        Text("Payment methods",color=Color.White,fontWeight=FontWeight.Bold)
        listOf("bKash","Nagad","Rocket").forEach { Card(colors=CardDefaults.cardColors(containerColor=Panel)) { Text(it,Modifier.padding(16.dp),color=Color.White) } }
        Text("Never share your PIN or OTP. Payment verification must be done securely.",color=Muted,fontSize=12.sp)
    }
}

@Composable fun ProfileScreen() {
    Column(Modifier.fillMaxSize().padding(20.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
        Text("PLAYER PROFILE",color=Gold,fontWeight=FontWeight.Bold,fontSize=24.sp)
        Text("MR•SHADOW•89",color=Color.White,fontSize=22.sp)
        Text("Login and registration backend not configured yet.",color=Muted)
        Button(onClick={},colors=ButtonDefaults.buttonColors(containerColor=Purple)) { Text("Login / Register (Demo)") }
    }
}

@Composable fun TournamentDialog(t:Tournament,onDismiss:()->Unit) {
    AlertDialog(onDismissRequest=onDismiss,containerColor=Panel,
        title={Text(t.title,color=Gold)}, text={Column {
            Text(t.subtitle,color=Color.White)
            Text(t.slots,color=Muted,modifier=Modifier.padding(top=8.dp))
            Text("Tournament entry and payment are demo-only in this starter.",color=Muted,modifier=Modifier.padding(top=8.dp))
        }},
        confirmButton={TextButton(onClick=onDismiss){Text("OK",color=Gold)}},
        dismissButton={TextButton(onClick=onDismiss){Text("Close",color=Muted)}})
}
