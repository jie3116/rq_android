package co.id.rqdf.rq_app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import co.id.rqdf.rq_app.data.InvoiceItem
import co.id.rqdf.rq_app.data.MockData

@Composable
fun ParentDashboardScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("Dashboard Wali Murid", style = MaterialTheme.typography.headlineSmall)
            Text("Laporan untuk: tri wahyuni", style = MaterialTheme.typography.bodyMedium)
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Program Majelis Ta'lim", style = MaterialTheme.typography.titleSmall)
                        Text("Anda sudah terdaftar sebagai peserta.", style = MaterialTheme.typography.bodySmall)
                    }
                    Text(
                        "Dashboard Majelis",
                        modifier = Modifier
                            .background(Color(0xFF1C9D50), RoundedCornerShape(6.dp))
                            .padding(horizontal = 10.dp, vertical = 6.dp),
                        color = Color.White,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Pengumuman 1", modifier = Modifier.background(Color(0xFFDDEBFF), RoundedCornerShape(6.dp)).padding(8.dp))
                Text("Dashboard", modifier = Modifier.background(Color.White, RoundedCornerShape(6.dp)).padding(8.dp))
            }
        }

        item {
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                MockData.parentSummary.forEach {
                    Card(
                        modifier = Modifier.width(220.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(it.title, style = MaterialTheme.typography.labelMedium, color = Color(0xFF1B6CA8))
                            Text(it.value, style = MaterialTheme.typography.titleLarge)
                            Text(it.subtitle, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        item {
            Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MockData.parentMenu.forEachIndexed { index, menu ->
                    Text(
                        menu,
                        modifier = Modifier
                            .background(if (index == 0) Color(0xFF2F80ED) else Color.White, RoundedCornerShape(8.dp))
                            .border(1.dp, Color(0xFFD9D9D9), RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        color = if (index == 0) Color.White else Color(0xFF1F3A56),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        item {
            FinanceSection(invoices = MockData.parentInvoices)
        }

        item {
            Text("Aktivitas Terbaru", style = MaterialTheme.typography.titleMedium)
        }

        items(MockData.parentTimeline) { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(item.title, style = MaterialTheme.typography.titleSmall)
                    Text(item.description, style = MaterialTheme.typography.bodyMedium)
                    Text(item.meta, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
private fun FinanceSection(invoices: List<InvoiceItem>) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                "Rincian Tagihan & Pembayaran",
                modifier = Modifier
                    .background(Color(0xFFFFC107), RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                style = MaterialTheme.typography.titleSmall
            )

            Text(
                "Terdapat tagihan belum lunas sebesar Rp 350.000.",
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFEBEE), RoundedCornerShape(6.dp))
                    .padding(10.dp),
                color = Color(0xFFB71C1C),
                style = MaterialTheme.typography.bodySmall
            )

            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                Column(modifier = Modifier.width(700.dp)) {
                    FinanceHeaderRow()
                    invoices.forEach { FinanceDataRow(it) }
                }
            }
        }
    }
}

@Composable
private fun FinanceHeaderRow() {
    Row(modifier = Modifier.fillMaxWidth().background(Color(0xFF1F2937)).padding(8.dp)) {
        listOf("No. Invoice", "Keterangan", "Jatuh Tempo", "Total", "Sisa", "Status").forEach {
            Text(it, modifier = Modifier.weight(1f), color = Color.White, style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
private fun FinanceDataRow(item: InvoiceItem) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Text(item.invoiceNo, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
        Text(item.description, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
        Text(item.dueDate, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
        Text(item.total, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
        Text(item.remaining, modifier = Modifier.weight(1f), color = Color(0xFFD32F2F), style = MaterialTheme.typography.bodySmall)
        Text(item.status, modifier = Modifier.weight(1f), color = Color(0xFFD32F2F), style = MaterialTheme.typography.labelSmall)
    }
}