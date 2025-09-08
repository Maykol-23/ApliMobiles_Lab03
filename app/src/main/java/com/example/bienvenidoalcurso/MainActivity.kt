package com.example.bienvenidoalcurso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.google.accompanist.flowlayout.FlowColumn
import com.google.accompanist.flowlayout.FlowRow
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ShowcaseApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowcaseApp() {
    val snackbarHostState = remember { SnackbarHostState() }
    var showDialog by remember { mutableStateOf(false) }
    var showAlert by remember { mutableStateOf(false) }
    val pagerState = rememberPagerState(pageCount = { 3 })

    Scaffold(
        topBar = { TopAppBar(title = { Text("UI Showcase") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAlert = true }) {
                Icon(Icons.Default.Add, contentDescription = "FAB")
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                    label = { Text("Settings") }
                )
            }
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // ConstraintLayout
            item {
                ConstraintLayout(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    val (title, subtitle) = createRefs()
                    Text(
                        "ConstraintLayout Title",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        modifier = Modifier.constrainAs(title) {
                            top.linkTo(parent.top)
                            start.linkTo(parent.start)
                        }
                    )
                    Text(
                        "Subtitle aligned below",
                        modifier = Modifier.constrainAs(subtitle) {
                            top.linkTo(title.bottom, margin = 8.dp)
                            start.linkTo(title.start)
                        }
                    )
                }
            }

            // Card + Inputs
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        var text by remember { mutableStateOf("") }
                        OutlinedTextField(
                            value = text,
                            onValueChange = { text = it },
                            label = { Text("OutlinedTextField") }
                        )
                        Spacer(Modifier.height(8.dp))

                        var checked by remember { mutableStateOf(false) }
                        Checkbox(checked = checked, onCheckedChange = { checked = it })

                        var switchOn by remember { mutableStateOf(false) }
                        Switch(checked = switchOn, onCheckedChange = { switchOn = it })

                        var radioSelected by remember { mutableStateOf("A") }
                        Row {
                            RadioButton(
                                selected = radioSelected == "A",
                                onClick = { radioSelected = "A" })
                            Text("Option A")
                            RadioButton(
                                selected = radioSelected == "B",
                                onClick = { radioSelected = "B" })
                            Text("Option B")
                        }

                        Slider(value = 0.5f, onValueChange = {})
                        LinearProgressIndicator(progress = 0.5f)
                        CircularProgressIndicator()
                    }
                }
            }

            // LazyRow
            item {
                Text("LazyRow:", fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
                LazyRow {
                    items(5) { index ->
                        Card(
                            Modifier
                                .padding(8.dp)
                                .size(100.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("Item $index")
                            }
                        }
                    }
                }
            }

            // LazyVerticalGrid
            item {
                Text("LazyVerticalGrid:", fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
                LazyVerticalGrid(columns = GridCells.Fixed(2), modifier = Modifier.height(200.dp)) {
                    items(4) { index ->
                        Card(
                            Modifier
                                .padding(8.dp)
                                .fillMaxSize()
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("Grid $index")
                            }
                        }
                    }
                }
            }

            // FlowRow / FlowColumn
            item {
                Text("FlowRow & FlowColumn:", fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
                FlowRow {
                    repeat(5) { Text("Chip $it", modifier = Modifier.padding(8.dp)) }
                }
                FlowColumn {
                    repeat(3) { Text("Chip Col $it", modifier = Modifier.padding(8.dp)) }
                }
            }

            // Pager
            item {
                Text("Pager:", fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
                HorizontalPager(state = pagerState, modifier = Modifier.height(150.dp)) { page ->
                    Card(
                        Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("Page $page")
                        }
                    }
                }
            }

            // Divider + Icon
            item {
                Divider(modifier = Modifier.padding(vertical = 16.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Este es un Icon con Divider arriba")
                }
            }

            // TabRow
            item {
                var selectedTab by remember { mutableStateOf(0) }
                TabRow(selectedTabIndex = selectedTab) {
                    Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Tab 1") })
                    Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Tab 2") })
                }
            }

            // Botón para mostrar Snackbar
            item {
                Button(
                    onClick = {
                        showDialog = true
                        LaunchedEffect(Unit) {
                            snackbarHostState.showSnackbar("Snackbar mostrado")
                        }
                    },
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("Mostrar Snackbar + Dialog")
                }
            }
        }
    }

    // AlertDialog
    if (showAlert) {
        AlertDialog(
            onDismissRequest = { showAlert = false },
            confirmButton = {
                TextButton(onClick = { showAlert = false }) { Text("OK") }
            },
            title = { Text("Alerta") },
            text = { Text("Este es un AlertDialog") }
        )
    }

    // Dialog
    if (showDialog) {
        Dialog(onDismissRequest = { showDialog = false }) {
            Surface(shape = MaterialTheme.shapes.medium) {
                Text("Este es un Dialog", modifier = Modifier.padding(16.dp))
            }
        }
    }
}
