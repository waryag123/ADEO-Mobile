package pro.adeo.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFFF4F6FA)
private val Blue = Color(0xFFFF7A1A)
private val Page = Color(0xFF101318)
private val Panel = Color(0xFF1B2028)
private val Muted = Color(0xFF9AA4B2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AdeoApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdeoApp() {
    var screen by remember { mutableStateOf("home") }
    var vin by remember { mutableStateOf("") }
    var frame by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var catalog by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = darkColorScheme(primary = Blue, background = Page, surface = Panel, onPrimary = Color(0xFF17191D), onBackground = Navy, onSurface = Navy)) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("ADEO", fontWeight = FontWeight.Black, letterSpacing = 1.5.sp, color = Color.White) },
                    navigationIcon = {
                        if (screen != "home") IconButton(onClick = { screen = "home"; message = "" }) {
                            Icon(Icons.Default.ArrowBack, "Назад", tint = Color.White)
                        }
                    },
                    actions = { IconButton(onClick = { screen = "cart" }) { Icon(Icons.Default.ShoppingBasket, "Корзина", tint = Color.White) } },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Navy)
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    NavigationBarItem(selected = screen == "home" || screen == "fiat", onClick = { screen = "home" }, icon = { Icon(Icons.Default.DirectionsCar, null) }, label = { Text("Каталоги") })
                    NavigationBarItem(selected = screen == "search", onClick = { screen = "search" }, icon = { Icon(Icons.Default.Search, null) }, label = { Text("Поиск") })
                    NavigationBarItem(selected = screen == "cart", onClick = { screen = "cart" }, icon = { Icon(Icons.Default.ShoppingBasket, null) }, label = { Text("Корзина") })
                }
            },
            containerColor = Page
        ) { padding ->
            when (screen) {
                "home" -> HomeScreen(padding) { screen = "fiat" }
                "fiat" -> FiatScreen(padding, vin, { vin = it }, frame, { frame = it }, model, { model = it }, catalog, { catalog = it }, message, { message = it })
                "search" -> PlaceholderScreen(padding, "Поиск запчастей", "Поиск по артикулу и наименованию подключим после изучения источника данных ADEO.PRO.")
                "cart" -> PlaceholderScreen(padding, "Корзина", "Корзина появится здесь после подключения разрешённого API и механизма оформления заказа.")
            }
        }
    }
}

@Composable
fun HomeScreen(padding: PaddingValues, onFiat: () -> Unit) {
    Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text("Запчасти.\nТочно по вашему авто.", fontSize = 31.sp, lineHeight = 36.sp, fontWeight = FontWeight.Bold, color = Navy)
        Spacer(Modifier.height(8.dp))
        Text("Подбор по VIN, модели или каталогу", color = Muted)
        Spacer(Modifier.height(22.dp))
        Card(onClick = onFiat, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Panel), elevation = CardDefaults.cardElevation(2.dp)) {
            Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(52.dp).background(Color(0xFF33251C), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.DirectionsCar, null, tint = Blue, modifier = Modifier.size(29.dp))
                }
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text("Fiat Professional", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Navy)
                    Text("VIN, Frame и подбор по модели", color = Muted, fontSize = 13.sp)
                }
                Text("›", fontSize = 30.sp, color = Blue)
            }
        }
        Spacer(Modifier.height(18.dp))
        Spacer(Modifier.height(18.dp))
        Text("БЫСТРЫЙ ДОСТУП", color = Blue, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(8.dp))
        Text("Другие марки и каталоги появятся после подключения реальных данных ADEO.PRO.", color = Muted, fontSize = 13.sp)
    }
}

@Composable
fun FiatScreen(
    padding: PaddingValues,
    vin: String, onVin: (String) -> Unit,
    frame: String, onFrame: (String) -> Unit,
    model: String, onModel: (String) -> Unit,
    catalog: String, onCatalog: (String) -> Unit,
    message: String, onMessage: (String) -> Unit
) {
    Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 18.dp)) {
        Text("КАТАЛОГ АВТОМОБИЛЯ", color = Blue, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.6.sp)
        Text("Fiat Professional", color = Navy, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Text("Подбор запчастей", color = Muted, fontSize = 14.sp)
        Text("Выберите удобный способ поиска автомобиля", color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(22.dp))

        SectionCard("Поиск по VIN / Frame", "Введите VIN или номер кузова автомобиля") {
            OutlinedTextField(value = frame, onValueChange = onFrame, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Например, ZFA...") }, singleLine = true, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters))
            Spacer(Modifier.height(10.dp))
            Button(onClick = { onMessage(if (frame.isBlank()) "Введите VIN или номер кузова." else "Поиск VIN/Frame пока работает как макет: для реального результата нужно подключить источник данных ADEO.PRO.") }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Search, null); Spacer(Modifier.width(8.dp)); Text("Найти автомобиль") }
        }
        Spacer(Modifier.height(14.dp))
        SectionCard("Поиск по VIN", "Введите VIN автомобиля") {
            OutlinedTextField(value = vin, onValueChange = onVin, modifier = Modifier.fillMaxWidth(), placeholder = { Text("17 символов VIN") }, singleLine = true, keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Characters))
            Spacer(Modifier.height(10.dp))
            OutlinedButton(onClick = { onMessage(if (vin.isBlank()) "Введите VIN автомобиля." else "VIN принят. Для получения комплектации необходимо подключение к каталогу ADEO.PRO.") }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Search, null); Spacer(Modifier.width(8.dp)); Text("Найти по VIN") }
        }
        Spacer(Modifier.height(14.dp))
        SectionCard("Подбор по параметрам", "Выберите модель и каталог") {
            SelectionField("Модель", model.ifBlank { "Выберите модель" }) { onMessage("Список моделей пока не загружен. Нужно получить его из ADEO.PRO, чтобы не подставлять вымышленные варианты.") }
            Spacer(Modifier.height(8.dp))
            SelectionField("Каталог", catalog.ifBlank { "Выберите каталог" }) { onMessage("Сначала загрузим реальные варианты каталога ADEO.PRO.") }
            Spacer(Modifier.height(12.dp))
            Button(onClick = { onMessage("Для подбора нужны реальные значения модели и каталога из ADEO.PRO.") }, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Tune, null); Spacer(Modifier.width(8.dp)); Text("Подобрать") }
        }
        if (message.isNotBlank()) {
            Spacer(Modifier.height(14.dp))
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF2A241F)), shape = RoundedCornerShape(12.dp)) {
                Text(message, Modifier.padding(14.dp), color = Navy, fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("ADEO MOBILE  ·  ПРОТОТИП 0.2", color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)
    }
}

@Composable
fun SectionCard(title: String, subtitle: String, content: @Composable ColumnScope.() -> Unit) {
    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Panel), elevation = CardDefaults.cardElevation(1.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Navy)
            Spacer(Modifier.height(3.dp))
            Text(subtitle, fontSize = 12.sp, color = Muted)
            Spacer(Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
fun SelectionField(label: String, value: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(10.dp)).clickable(onClick = onClick).padding(horizontal = 13.dp, vertical = 15.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = Muted, fontSize = 13.sp, modifier = Modifier.width(72.dp))
        Text(value, color = Navy, fontSize = 14.sp, modifier = Modifier.weight(1f))
        Text("⌄", color = Blue, fontSize = 20.sp)
    }
}

@Composable
fun PlaceholderScreen(padding: PaddingValues, title: String, body: String) {
    Column(Modifier.padding(padding).fillMaxSize().padding(22.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, fontSize = 25.sp, fontWeight = FontWeight.Bold, color = Navy)
        Spacer(Modifier.height(10.dp))
        Text(body, color = Muted)
    }
}
