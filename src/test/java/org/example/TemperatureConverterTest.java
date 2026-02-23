package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class TemperatureConverterTest {
    private final TemperatureConverter converter = new TemperatureConverter();

    // 1️⃣ Known Celsius → Fahrenheit values
    @Test
    void celsiusToFahrenheitKnownValues() {
        assertEquals(68.0, converter.celsiusToFahrenheit(20), 0.001);
        assertEquals(212.0, converter.celsiusToFahrenheit(100), 0.001);
    }

    // 2️⃣ Known Fahrenheit → Celsius values
    @Test
    void fahrenheitToCelsiusKnownValues() {
        assertEquals(20.0, converter.fahrenheitToCelsius(68), 0.001);
        assertEquals(100.0, converter.fahrenheitToCelsius(212), 0.001);
    }

    // 3️⃣ Negative Celsius values convert correctly
    @Test
    void negativeCelsiusConversion() {
        assertEquals(14.0, converter.celsiusToFahrenheit(-10), 0.001);
    }

    // 4️⃣ Large Fahrenheit values convert correctly
    @Test
    void largeFahrenheitConversion() {
        assertEquals(537.78, converter.fahrenheitToCelsius(1000), 0.01);
    }

    // 5️⃣ 0°C equals 32°F
    @Test
    void zeroCelsiusEqualsThirtyTwoFahrenheit() {
        assertEquals(32.0, converter.celsiusToFahrenheit(0), 0.001);
    }


}