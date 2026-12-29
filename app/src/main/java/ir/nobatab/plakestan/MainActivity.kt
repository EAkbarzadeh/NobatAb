
package ir.nobatab.plakestan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

data class Farmer(
    val name: String,
    val duration: String,
    val start: String,
    val end: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(
                LocalLayoutDirection provides LayoutDirection.Rtl
            ) {
                NobatAbApp()
            }
        }
    }
}

@Composable
fun NobatAbApp() {
    var search by remember { mutableStateOf("") }

    val farmers = listOf(
        Farmer("علی رضایی", "۲ ساعت", "۶:۰۰", "۸:۰۰"),
        Farmer("حسین محمدی", "۳ ساعت", "۸:۰۰", "۱۱:۰۰"),
        Farmer("محمد کریمی", "۲ ساعت", "۱۱:۰۰", "۱۳:۰۰"),
        Farmer("رضا احمدی", "۲ ساعت", "۱۳:۰۰", "۱۵:۰۰"),
        Farmer("مهدی حسینی", "۳ ساعت", "۱۵:۰۰", "۱۸:۰۰")
    )

    val filtered = farmers.filter {
        it.name.contains(search.trim())
    }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            "نوبت‌آب",
                            fontWeight = FontWeight.Bold
                        )
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {
                Text(
                    "چاه پلاکستان",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "روستای جابوز - شهرستان خلیل‌آباد",
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("مسئول چاه: سید علی حسینی")

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    "برنامه نوبت‌های آبیاری",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    label = { Text("جستجوی نام کشاورز") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("نام کشاورز", fontWeight = FontWeight.Bold)
                    Text("شروع و پایان", fontWeight = FontWeight.Bold)
                }

                HorizontalDivider()

                LazyColumn(
                    modifier = Modifier.weight(1f)
                ) {
                    items(filtered) { farmer ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp)
                        ) {
                            Text(
                                farmer.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text("مدت آبیاری: ${farmer.duration}")
                            Text(
                                "از ساعت ${farmer.start} تا ${farmer.end}"
                            )
                        }
                        HorizontalDivider()
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "این نسخه آزمایشی است؛ اطلاعات فعلاً نمونه هستند.",
                    fontSize = 12.sp
                )
            }
        }
    }
}
