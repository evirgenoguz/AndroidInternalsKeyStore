package com.evirgenoguz.androidinternalskeystore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.evirgenoguz.androidinternalskeystore.ui.theme.AndroidInternalsKeyStoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidInternalsKeyStoreTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        var encrypted by remember { mutableStateOf<ByteArray?>(null) }
                        var decrypted by remember { mutableStateOf<ByteArray?>(null) }
                        Button(
                            onClick = {
                                encrypted = Crypto.encrypt("Hello World!".encodeToByteArray())
                            }
                        ) {
                            Text("Encrypt Data")
                        }
                        encrypted?.let {
                            Text(text = "Encrypted Data: ${it.decodeToString()}")
                        }
                        Button(
                            onClick = {
                                encrypted?.let {
                                    decrypted = Crypto.decrypt(it)
                                }
                            }
                        ) {
                            Text("Decrypt Data")
                        }
                        decrypted?.let {
                            Text(text = "Decrypt Data: ${it.decodeToString()}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AndroidInternalsKeyStoreTheme {
        Greeting("Android")
    }
}