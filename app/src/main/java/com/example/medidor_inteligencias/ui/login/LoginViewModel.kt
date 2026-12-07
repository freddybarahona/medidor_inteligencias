package com.example.medidor_inteligencias.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.medidor_inteligencias.data.ServiceLocator
import com.example.medidor_inteligencias.data.repository.AuthRepository
import com.example.medidor_inteligencias.data.repository.LoginResult
import kotlinx.coroutines.launch

//memoria de la pantalla LoginActivity

class LoginViewModel(
    private val repo: AuthRepository = ServiceLocator.authRepository
) : ViewModel() {

    var cargando by mutableStateOf(false)
        private set

    var mensaje by mutableStateOf<String?>(null)
        private set

    // correo del login exitoso; null = nada que navegar
    var loginExitoso by mutableStateOf<String?>(null)
        private set

    fun entrar(email: String, password: String) {
        viewModelScope.launch {
            cargando = true
            mensaje = null

            val emailLimpio = email.trim()

            when (repo.login(emailLimpio, password)) {
                is LoginResult.Ok -> loginExitoso = emailLimpio
                LoginResult.BadCredentials -> mensaje = "Credenciales inválidas"
                LoginResult.Error -> mensaje = "No se pudo conectar"
            }

            cargando = false
        }
    }

    fun consumirLogin() {
        loginExitoso = null
    }
}