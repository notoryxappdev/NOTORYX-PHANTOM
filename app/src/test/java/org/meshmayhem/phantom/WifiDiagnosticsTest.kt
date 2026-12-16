package org.meshmayhem.phantom
import org.junit.Assert.*
import org.junit.Test
class WifiDiagnosticsTest {
    @Test fun channels() {
        assertEquals(1, WifiDiagnostics.channel(2412))
        assertEquals(14, WifiDiagnostics.channel(2484))
        assertEquals(36, WifiDiagnostics.channel(5180))
        assertEquals(1, WifiDiagnostics.channel(5955))
        assertNull(WifiDiagnostics.channel(100))
    }
    @Test fun signal() { assertEquals("Good", WifiDiagnostics.signalQuality(-60)) }
}
