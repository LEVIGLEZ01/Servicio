package com.example.servicio9a

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

// Definimos los posibles estados de la UI
sealed class UiState {
    object Loading : UiState()
    data class Success(val users: List<User>) : UiState()
    data class Error(val message: String) : UiState()
}

class UserViewModel : ViewModel() {

    // Estado privado mutable
    private val _uiState = mutableStateOf<UiState>(UiState.Loading)
    // Estado público inmutable que la UI observará
    val uiState: State<UiState> = _uiState

    init {
        // Al iniciar el ViewModel, se obtienen los usuarios
        fetchUsers()
    }

    private fun fetchUsers() {
        // Se establece el estado a "Cargando"
        _uiState.value = UiState.Loading
        // Usamos viewModelScope para lanzar una corrutina segura
        viewModelScope.launch {
            try {
                // Llamada a la API a través de Retrofit
                val users = RetrofitInstance.api.getUsers()
                _uiState.value = UiState.Success(users)
            } catch (e: Exception) {
                // Si hay un error, se actualiza el estado
                _uiState.value = UiState.Error("Error al cargar los datos: ${e.message}")
            }
        }
    }
}
