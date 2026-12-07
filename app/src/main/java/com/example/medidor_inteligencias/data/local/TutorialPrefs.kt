package com.example.medidor_inteligencias.data.local

import android.content.Context
import androidx.core.content.edit

class TutorialPrefs (context: Context){
    //prefs = preferences y es una variable que se inicializa en el constructor de la clase con el contexto de la aplicación
    private val prefs = context.getSharedPreferences("tutorial_prefs", Context.MODE_PRIVATE)

    //una marca por correo, normalizada a minusculas y sin espacios en blanco(trim)
    private fun clave(email: String)=
        "visto_" + email.trim().lowercase().ifEmpty { "anonimo" }

    //obtiene el valor de la marca del correo en las preferencias compartidas y lo devuelve como un booleano
    fun yaVisto(email: String):Boolean =
        prefs.getBoolean(clave(email), false)

    //guarda el valor de la marca del correo en las preferencias compartidas
    fun marcarVisto(email: String) {
        prefs.edit { putBoolean(clave(email), true) }
    }
}