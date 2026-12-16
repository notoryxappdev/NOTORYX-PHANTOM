package org.meshmayhem.phantom

object WifiDiagnostics {
    fun channel(frequencyMhz: Int): Int? = when {
        frequencyMhz == 2484 -> 14
        frequencyMhz in 2412..2472 && (frequencyMhz - 2407) % 5 == 0 -> (frequencyMhz - 2407) / 5
        frequencyMhz in 5005..5895 && frequencyMhz % 5 == 0 -> (frequencyMhz - 5000) / 5
        frequencyMhz == 5935 -> 2
        frequencyMhz in 5955..7115 && (frequencyMhz - 5950) % 5 == 0 -> (frequencyMhz - 5950) / 5
        else -> null
    }
    fun signalQuality(rssi: Int): String = when {
        rssi >= -50 -> "Excellent"
        rssi >= -65 -> "Good"
        rssi >= -80 -> "Fair"
        else -> "Weak"
    }
}
