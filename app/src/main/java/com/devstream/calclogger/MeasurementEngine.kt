package com.devstream.calclogger

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Data Class — неизменяемый контейнер для хранения одной записи замера
data class CalculationRecord(
    val timestamp: String,
    val paramA: Double,
    val paramB: Double,
    val result: Double
) {
    // Форматируем запись в красивую строку для журнала
    fun toLogLine(): String = "[$timestamp] $paramA × $paramB = ${"%.2f".format(Locale.US, result)}"
}

// Engine — чистое ядро расчетов (не зависит от интерфейса Android)
class MeasurementEngine {

    private val timeFormatter = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    /**
     * Принимает сырые строки из полей ввода, валидирует и возвращает готовую запись
     * или null, если данные некорректны.
     */
    fun calculateAndLog(rawA: String, rawB: String): CalculationRecord? {
        val a = rawA.trim().replace(',', '.').toDoubleOrNull()
        val b = rawB.trim().replace(',', '.').toDoubleOrNull()

        // Guard Clause (защитное условие): отсекаем мусор и отрицательные значения
        if (a == null || b == null || a < 0 || b < 0) {
            return null
        }

        val product = a * b
        val currentTime = timeFormatter.format(Date())

        return CalculationRecord(
            timestamp = currentTime,
            paramA = a,
            paramB = b,
            result = product
        )
    }
}
