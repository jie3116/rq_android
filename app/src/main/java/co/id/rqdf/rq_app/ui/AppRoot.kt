package co.id.rqdf.rq_app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun RqdfMobileApp() {
    var selectedRole by remember { mutableIntStateOf(0) }

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF0F2F5)) {
        Row(modifier = Modifier.fillMaxSize()) {
            DashboardSideBar()

            Column(modifier = Modifier.weight(1f)) {
                TopHeaderBar()
                TabRow(selectedTabIndex = selectedRole) {
                    Tab(selected = selectedRole == 0, onClick = { selectedRole = 0 }, text = { Text("Wali Murid") })
                    Tab(selected = selectedRole == 1, onClick = { selectedRole = 1 }, text = { Text("Majlis") })
                }

                when (selectedRole) {
                    0 -> ParentDashboardScreen()
                    else -> MajlisDashboardScreen()
                }
            }
        }
    }
}

@Composable
private fun DashboardSideBar() {
    Column(
        modifier = Modifier
            .width(120.dp)
            .fillMaxHeight()
            .background(Color(0xFF1F3A56))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("RQDF", color = Color.White, style = MaterialTheme.typography.titleMedium)
        Text("Management\nSystem", color = Color(0xFFBFD3E5), style = MaterialTheme.typography.bodySmall)
        Text("• Dashboard Wali", color = Color.White, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun TopHeaderBar() {
    Row(
        modifier = Modifier
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Dashboard", style = MaterialTheme.typography.titleMedium)
        Text("Wali Murid • Minggu, 08 Mar 2026", style = MaterialTheme.typography.bodySmall)
    }
}
