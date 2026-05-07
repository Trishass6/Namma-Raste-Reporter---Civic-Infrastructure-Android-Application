package com.nammaraste.reporter.util

import java.text.SimpleDateFormat
import java.util.*

object TicketIdGenerator {
    fun generate(autoId: Long): String {
        val date = SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Date())
        val paddedId = autoId.toString().padStart(5, '0')
        return "NR-$date-$paddedId"
    }
}
