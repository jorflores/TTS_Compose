package com.example.tts.utils

import android.content.Context
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

fun speakText(context: Context, text: String) {
    // Declaras la variable fuera del callback
    var textToSpeech: TextToSpeech? = null

    textToSpeech = TextToSpeech(context) { status ->
        if (status == TextToSpeech.SUCCESS) {
            val locSpanish = Locale.forLanguageTag("es-MX")
            val result = textToSpeech?.setLanguage(locSpanish)

            if (result == TextToSpeech.LANG_MISSING_DATA ||
                result == TextToSpeech.LANG_NOT_SUPPORTED
            ) {
                Log.d("TTS", "Idioma no soportado o falta data de voz")
                return@TextToSpeech
            }

            textToSpeech?.setSpeechRate(1.0f)
            textToSpeech?.speak(
                text,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "utteranceId"
            )

        } else {
            Log.d("TTS", "No se pudo inicializar TTS")
        }
    }
}
