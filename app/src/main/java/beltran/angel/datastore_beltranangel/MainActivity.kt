package beltran.angel.datastore_beltranangel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import beltran.angel.datastore_beltranangel.ui.theme.DataStore_BeltranAngelTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var dsManager: DataStoreManager
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        dsManager = DataStoreManager(this)

        setContent {
            DataStore_BeltranAngelTheme {
                val isLoggedIn by dsManager.isLoggedIn.collectAsStateWithLifecycle(false)


                if (isLoggedIn){
                    HomeScreen(
                        OnLogout = {
                            lifecycleScope.launch{
                                dsManager
                                    .logout()
                            }
                        }
                    )
                } else{
                    LoginScreen(
                        OnLogin = {email, password ->
                            if (email == "admin@mail.com" &&
                                password == "1234"){
                                lifecycleScope.launch { dsManager
                                    .setLoggedIn(true)}
                            }
                        }
                    )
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
    DataStore_BeltranAngelTheme {
        Greeting("Android")
    }
}