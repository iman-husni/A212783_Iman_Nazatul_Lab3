package com.example.a212783_iman_nazatul_lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a212783_iman_nazatul_lab3.ui.theme.WeVoltTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeVoltTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WeVoltMainLayout()
                }
            }
        }
    }
}

// --- 1. COMPONENT TOP BAR (BRANDING) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeVoltTopAppBar(modifier: Modifier = Modifier) {
    TopAppBar(
        title = {
            Row {
                Text(
                    text = "we",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "VOLT",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.primary,
                    fontStyle = FontStyle.Italic
                )
                Text(text = " ⚡", fontSize = 32.sp)
            }
        },
        modifier = modifier
    )
}

@Composable
fun WeVoltMainLayout() {
    var searchInput by remember { mutableStateOf("") }
    var statusText by remember { mutableStateOf("Where to bolt?") }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current

    Scaffold(
        topBar = {
            WeVoltTopAppBar()
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        // innerPadding keeps content from being hidden under the TopAppBar
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {

            Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {

                // SEARCH SECTION
                Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 15.dp)) {
                    Text(
                        text = statusText,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = searchInput,
                        onValueChange = { searchInput = it },
                        placeholder = { Text("Search location...", style = MaterialTheme.typography.bodyMedium) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(30.dp),
                        trailingIcon = {
                            IconButton(onClick = {
                                if (searchInput.isNotEmpty()) {
                                    statusText = "Bolting to $searchInput..."
                                    focusManager.clearFocus()
                                }
                            }) { Text("🔍") }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = {
                            if (searchInput.isNotEmpty()) {
                                statusText = "Bolting to $searchInput..."
                                focusManager.clearFocus()
                            }
                        })
                    )
                }

                CategorySection()

                SectionTitle("Popular Near You")
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
                    ChargerCard(R.drawable.bolt_station, "Bolt Station 01", "Kajang", "RM 0.80", "4.9") {
                        scope.launch { snackbarHostState.showSnackbar("Location saved!") }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    ChargerCard(R.drawable.home_ac_charger, "Home Plug", "Bangi", "RM 0.70", "5.0") {
                        scope.launch { snackbarHostState.showSnackbar("Location saved!") }
                    }
                }

                SectionTitle("Eco-Friendly Charging")
                Row(modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 110.dp)
                ) {
                    ChargerCard(R.drawable.solar_ev_station, "Solar Base", "Putrajaya", "RM 0.50", "4.5") {
                        scope.launch { snackbarHostState.showSnackbar("Location saved!") }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    // Menggunakan placeholder jika eco_friendly_charge tiada
                    ChargerCard(R.drawable.bolt_station, "Eco-Friendly", "Bangi", "RM 0.50", "5.0") {
                        scope.launch { snackbarHostState.showSnackbar("Location saved!") }
                    }
                }
            }
            BottomNavBox()
        }
    }
}
@Composable
private fun ChargerItemButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            // Guna Icons.Filled.ExpandLess (anak panah atas) atau ExpandMore (bawah)
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = "Expand Button",
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}
@Composable
fun ChargerCard(imgId: Int, name: String, loc: String, price: String, rating: String, onLike: () -> Unit) {
    var isLiked by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .width(260.dp)
            .padding(8.dp)
            // ANIMASI: Baris ni yang buat card slide smooth bila expanded berubah
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column {
            // Bahagian Gambar (Kekal sama macam sebelum ni)
            Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                Image(
                    painter = painterResource(id = imgId),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                IconButton(
                    onClick = { isLiked = !isLiked; if (isLiked) onLike() },
                    modifier = Modifier.align(Alignment.TopEnd).padding(8.dp).background(Color.Black.copy(alpha = 0.2f), CircleShape)
                ) {
                    Icon(imageVector = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder, contentDescription = null, tint = if (isLiked) Color.Red else Color.White)
                }
            }

            // Bahagian Content (Ada Spacer & Butang Baru)
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(text = loc, style = MaterialTheme.typography.bodyMedium)
                    }

                    // Spacer weight(1f) ni akan tolak butang ke hujung kanan
                    Spacer(modifier = Modifier.weight(1f))

                    ChargerItemButton(
                        expanded = expanded,
                        onClick = { expanded = !expanded } // Tukar state bila klik
                    )
                }

                // Info tambahan yang hanya muncul bila expanded == true
                if (expanded) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Charger Type: DC Fast Charger", style = MaterialTheme.typography.bodySmall)
                    Text("Status: Available", color = Color(0xFF4CAF50), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    Text("Contact: +60 12-345 6789", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "$price/kWh", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Black)
                    Text(text = "⭐ $rating")
                }
            }
        }
    }
}

@Composable
fun CategorySection() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        CategoryItem("Fast DC", "🚀", true)
        CategoryItem("Home AC", "🏠", false)
        CategoryItem("Solar", "☀️", false)
    }
}

@Composable
fun CategoryItem(label: String, icon: String, isActive: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(MaterialTheme.shapes.small)
                .background(if (isActive) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant)
                .wrapContentSize(Alignment.Center)
        ) {
            Text(text = icon, fontSize = 28.sp)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(start = 20.dp, top = 25.dp, bottom = 15.dp)
    )
}

@Composable
fun BottomNavBox() {
    Box(modifier = Modifier.fillMaxSize()) {
        Surface(
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(90.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 12.dp
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                NavItem("Explore", "🔍", MaterialTheme.colorScheme.primary)
                NavItem("Favourites", "🤍", Color.Gray)
                NavItem("Profile", "👤", Color.Gray)
            }
        }
    }
}

@Composable
fun NavItem(label: String, icon: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = icon, fontSize = 24.sp)
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = color)
    }
}

@Preview(showBackground = true)
@Composable
fun WeVoltLightPreview() {
    WeVoltTheme(darkTheme = false) {
        WeVoltMainLayout()
    }
}

@Preview(showBackground = true)
@Composable
fun WeVoltDarkPreview() {
    WeVoltTheme(darkTheme = true) {
        WeVoltMainLayout()
    }
}