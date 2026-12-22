package com.gchaos.app

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.gchaos.app.ui.FirstPageScreen
import com.gchaos.app.ui.theme.GChaosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                Color.TRANSPARENT,
                Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                Color.TRANSPARENT,
                Color.TRANSPARENT
            )
        )
        setContent {
            GChaosTheme {
                FirstPageScreen(
                    onChalChalHaveClick = {
                        Toast.makeText(
                            this,
                            getString(R.string.chal_chal_have),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            }
        }
    }
}
