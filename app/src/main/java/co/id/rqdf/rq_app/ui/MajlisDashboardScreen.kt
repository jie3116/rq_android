package co.id.rqdf.rq_app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import co.id.rqdf.rq_app.data.MockData

@Composable
fun MajlisDashboardScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Dashboard Majlis Ta'lim", style = MaterialTheme.typography.headlineSmall)
            Text("Referensi: versi web majlis dashboard", style = MaterialTheme.typography.bodySmall)
        }

        item { Text("Ringkasan", style = MaterialTheme.typography.titleMedium) }

        items(MockData.majlisSummary) { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(item.title, style = MaterialTheme.typography.titleSmall)
                    Text(item.value, style = MaterialTheme.typography.headlineSmall)
                    Text(item.subtitle, style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        item { Text("Kegiatan", style = MaterialTheme.typography.titleMedium) }

        items(MockData.majlisActivities) { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(item.title, style = MaterialTheme.typography.titleSmall)
                    Text(item.description, style = MaterialTheme.typography.bodyMedium)
                    Text(item.meta, style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}