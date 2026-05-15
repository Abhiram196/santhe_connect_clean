package com.santheconnect.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.santheconnect.app.ui.navigation.AppNavigation
import com.santheconnect.app.ui.theme.SantheConnectTheme
import org.osmdroid.config.Configuration

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        Configuration.getInstance().userAgentValue = packageName

        setContent {
            SantheConnectTheme {
                AppNavigation()
            }
        }
    }
}