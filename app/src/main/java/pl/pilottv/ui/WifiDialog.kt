package pl.pilottv.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

/** Prośba o włączenie Wi-Fi. Zostaje na ekranie do połączenia z siecią albo do „Nie teraz”. */
@Composable
fun WifiDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Włącz Wi-Fi") },
        text = {
            Text(
                "Telefon nie jest w sieci Wi-Fi. Pilot działa tylko w tej samej sieci co telewizor i dekoder. " +
                    "Po połączeniu z siecią to okno zniknie.",
            )
        },
        confirmButton = { Button(onClick = { openWifiSettings(context) }) { Text("Włącz Wi-Fi") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Nie teraz") } },
    )
}

/** Od Androida 10 aplikacja nie może sama włączyć Wi-Fi, więc otwieramy panel systemowy z przełącznikiem. */
fun openWifiSettings(context: Context) {
    val action = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        Settings.Panel.ACTION_WIFI
    } else {
        Settings.ACTION_WIFI_SETTINGS
    }
    try {
        context.startActivity(Intent(action))
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, "Włącz Wi-Fi w ustawieniach telefonu.", Toast.LENGTH_LONG).show()
    }
}
