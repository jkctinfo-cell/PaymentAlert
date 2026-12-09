package com.example.paymentalert

object PaymentParser {

    private val amountRegex =
        Regex("""(?:₹|rs\.?|inr)\s?([0-9][0-9,]*(?:\.[0-9]{1,2})?)""", RegexOption.IGNORE_CASE)

    // Paisa aaya hai - ye words hone chahiye
    private val receivedWords = listOf(
        "received", "credited", "paid you", "sent you", "deposited", "जमा", "प्राप्त"
    )

    // Paisa gaya hai / request hai - inhe ignore karo
    private val blockWords = listOf(
        "debited", "sent to", "paid to", "you paid", "withdrawn",
        "requested", "request", "failed", "declined", "reminder"
    )

    /** Agar message "paisa mila" type ka hai to amount (jaise "500" ya "1250.50") return karta hai, warna null. */
    fun extractAmount(text: String): String? {
        val t = text.lowercase()
        if (blockWords.any { t.contains(it) }) return null
        if (receivedWords.none { t.contains(it) }) return null

        val raw = amountRegex.find(text)?.groupValues?.get(1) ?: return null
        return raw.replace(",", "").removeSuffix(".00").removeSuffix(".0")
    }
}
