package com.example.paymentalert

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

object Speaker {
    private var tts: TextToSpeech? = null
    private var ready = false
    private var pending: String? = null
    private var lastAmount = ""
    private var lastTime = 0L

    private fun init(ctx: Context) {
        if (tts != null) return
        tts = TextToSpeech(ctx.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val r = tts?.setLanguage(Locale("hi", "IN"))
                if (r == TextToSpeech.LANG_MISSING_DATA || r == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts?.setLanguage(Locale.ENGLISH)
                }
                ready = true
                pending?.let { say(it) }
                pending = null
            }
        }
    }

    private fun say(text: String) {
        tts?.speak(text, TextToSpeech.QUEUE_ADD, null, "payment")
    }

    /** Amount bolta hai. Same amount 30 sec ke andar dobara aaye (SMS + notification) to ek hi baar bolega. */
    @Synchronized
    fun announce(ctx: Context, amount: String) {
        val now = System.currentTimeMillis()
        if (amount == lastAmount && now - lastTime < 30_000) return
        lastAmount = amount
        lastTime = now

        init(ctx)
        val sentence = "$amount rupaye prapt hue"
        if (ready) say(sentence) else pending = sentence
    }
}
