package com.example.medidor_inteligencias

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.medidor_inteligencias.data.local.TutorialPrefs
import com.example.medidor_inteligencias.ui.theme.Medidor_inteligenciasTheme
import com.example.medidor_inteligencias.ui.tutorial.TutorialScreen

class TutorialActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val email = intent.getStringExtra("email").orEmpty()

        setContent {
            Medidor_inteligenciasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { inner ->
                    TutorialScreen(
                        modifier = Modifier.padding(inner),
                        onFinish = {
                            TutorialPrefs(applicationContext).marcarVisto(email)
                            startActivity(
                                Intent(this@TutorialActivity, MedidoresActivity::class.java)
                            )
                            finish()
                        }
                    )
                }
            }
        }
    }
}