package co.id.rqdf.rq_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import co.id.rqdf.rq_app.ui.RqdfMobileApp
import co.id.rqdf.rq_app.ui.theme.Rq_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Rq_appTheme {
                RqdfMobileApp()
            }
        }
    }
}