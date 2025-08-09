package dennis.kariuki.milk_collectors.ui

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavBackStackEntry
import org.json.JSONObject
import java.net.URLDecoder

@Composable
fun FarmerProfileScreen(backStackEntry: NavBackStackEntry, navController: NavController) {
    val rawArg = backStackEntry.arguments?.getString("qrCode") ?: ""
    val token = remember { URLDecoder.decode(rawArg, "UTF-8") }

    var plain by remember { mutableStateOf<String?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(token) {
        try {
            val decrypted = AESHelper.decryptToken(token)
            plain = decrypted
            Log.d("FarmerProfile", "Decrypted -> $decrypted")
        } catch (e: Exception) {
            Log.e("FarmerProfile", "Decrypt failed", e)
            error = "Failed to decrypt: ${e.message}"
        }
    }

    Scaffold { padding ->
        Box(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) {
            when {
                error != null -> Text(error!!, color = MaterialTheme.colorScheme.error, modifier = Modifier.align(Alignment.Center))
                plain == null -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                else -> {
                    // Parse plaintext returned by Flask:
                    // CASE A: Pipe-separated "first|second|last|age|location|id_no|phone|cows"
                    // CASE B: JSON {"first_name":...}
                    val farmerMap = try {
                        // try JSON
                        val obj = JSONObject(plain!!)
                        mapOf(
                            "First name" to obj.optString("first_name"),
                            "Second name" to obj.optString("second_name"),
                            "Last name" to obj.optString("last_name"),
                            "Age" to obj.optString("age"),
                            "Location" to obj.optString("location"),
                            "ID Number" to obj.optString("id_number"),
                            "Phone" to obj.optString("phone"),
                            "Cows" to obj.optString("cows")
                        )
                    } catch (_: Exception) {
                        // fallback to pipe-split
                        val parts = plain!!.split("|")
                        mapOf(
                            "First name" to parts.getOrNull(0).orEmpty(),
                            "Second name" to parts.getOrNull(1).orEmpty(),
                            "Last name" to parts.getOrNull(2).orEmpty(),
                            "Age" to parts.getOrNull(3).orEmpty(),
                            "Location" to parts.getOrNull(4).orEmpty(),
                            "ID Number" to parts.getOrNull(5).orEmpty(),
                            "Phone" to parts.getOrNull(6).orEmpty(),
                            "Cows" to parts.getOrNull(7).orEmpty()
                        )
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(8.dp)) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Farmer Details", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(bottom = 8.dp))
                                farmerMap.forEach { (label, value) ->
                                    Text("$label: $value", style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}