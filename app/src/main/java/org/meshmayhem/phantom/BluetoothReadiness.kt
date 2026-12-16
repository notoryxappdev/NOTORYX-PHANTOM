package org.meshmayhem.phantom

import android.Manifest
import android.bluetooth.BluetoothManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build

enum class BluetoothReadiness { UNSUPPORTED, PERMISSION_REQUIRED, DISABLED, READY, UNAVAILABLE }

fun bluetoothReadiness(context: Context): BluetoothReadiness {
    val manager = context.getSystemService(BluetoothManager::class.java)
        ?: return BluetoothReadiness.UNSUPPORTED
    val adapter = manager.adapter ?: return BluetoothReadiness.UNSUPPORTED
    val permission = if (Build.VERSION.SDK_INT >= 31) Manifest.permission.BLUETOOTH_CONNECT else Manifest.permission.BLUETOOTH
    if (context.checkSelfPermission(permission) != PackageManager.PERMISSION_GRANTED)
        return BluetoothReadiness.PERMISSION_REQUIRED
    return try {
        if (adapter.isEnabled) BluetoothReadiness.READY else BluetoothReadiness.DISABLED
    } catch (_: SecurityException) {
        BluetoothReadiness.PERMISSION_REQUIRED
    } catch (_: IllegalStateException) {
        BluetoothReadiness.UNAVAILABLE
    }
}
