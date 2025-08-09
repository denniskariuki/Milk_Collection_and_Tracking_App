package dennis.kariuki.milk_collectors.ui

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavController
import dennis.kariuki.milk_collectors.R
import dennis.kariuki.milk_collectors.utils.SessionManager
import java.util.concurrent.Executor

val TwCenFont = FontFamily(Font(R.font.tw_cen_mt))

@Composable
fun FieldOfficerLoginScreen(navController: NavController) {
    val context = LocalContext.current
    val activity = context as? FragmentActivity
    val executor = ContextCompat.getMainExecutor(context)

    // Camera permission handling
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            navController.navigate("farmerScan")
        } else {
            Toast.makeText(context, "Camera permission is required", Toast.LENGTH_SHORT).show()
        }
    }

    // Biometric authentication setup
    val biometricManager = BiometricManager.from(context)
    val canAuthenticate = remember {
        biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG) ==
                BiometricManager.BIOMETRIC_SUCCESS
    }

    val biometricPrompt = remember {
        BiometricPrompt(
            activity ?: return@remember BiometricPrompt(FragmentActivity(), executor, object : BiometricPrompt.AuthenticationCallback() {}),
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    Toast.makeText(context, "Fingerprint matched, login successful", Toast.LENGTH_SHORT).show()
                    SessionManager.setLoggedIn(context, true)
                    navController.navigate("farmerScan") {
                        popUpTo("fieldOfficerLogin") { inclusive = true }
                    }
                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    Toast.makeText(context, "Fingerprint not matched", Toast.LENGTH_SHORT).show()
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    Toast.makeText(context, "Authentication error: $errString", Toast.LENGTH_SHORT).show()
                }
            }
        )
    }

    val promptInfo = remember {
        BiometricPrompt.PromptInfo.Builder()
            .setTitle("Biometric Authentication")
            .setSubtitle("Use fingerprint to login")
            .setNegativeButtonText("Cancel")
            .build()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Milk Collection and Tracking App",
            style = TextStyle(
                fontFamily = TwCenFont,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF37474F)
            ),
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Text(
            text = "Field Officer Log In",
            style = TextStyle(
                fontFamily = TwCenFont,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            ),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // QR Code Login Button
        Button(
            onClick = {
                val permissionCheck = ContextCompat.checkSelfPermission(
                    context, Manifest.permission.CAMERA
                )
                if (permissionCheck == PackageManager.PERMISSION_GRANTED) {
                    navController.navigate("farmerScan")
                } else {
                    cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF0288D1),
                contentColor = Color.White
            )
        ) {
            Text("Login with QR Code", style = TextStyle(fontFamily = TwCenFont, fontSize = 16.sp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Fingerprint Login Button
        Button(
            onClick = {
                if (canAuthenticate) {
                    try {
                        biometricPrompt.authenticate(promptInfo)
                    } catch (e: Exception) {
                        Toast.makeText(context, "Authentication error: ${e.message}", Toast.LENGTH_SHORT).show()
                        Log.e("BiometricAuth", "Error: ${e.stackTraceToString()}")
                    }
                } else {
                    Toast.makeText(
                        context,
                        "Biometric authentication not available on this device",
                        Toast.LENGTH_LONG
                    ).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RectangleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF43A047),
                contentColor = Color.White
            )
        ) {
            Text("Login with Fingerprint", style = TextStyle(fontFamily = TwCenFont, fontSize = 16.sp))
        }
    }
}