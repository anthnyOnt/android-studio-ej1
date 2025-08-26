package com.example.ucbapp.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucbapp.domain.model.UserModel
import com.example.ucbapp.domain.usecase.FindByNickNameUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class LoginViewModel (
    val usecase: FindByNickNameUseCase
): ViewModel() {
    sealed class LoginStateUI() {
        object Init: LoginStateUI()
        object Loading: LoginStateUI()
        class Error(val message: String): LoginStateUI()
        class Success(val login: UserModel): LoginStateUI()
    }
    private val _state = MutableStateFlow<LoginStateUI>(LoginStateUI.Init)

    val state : StateFlow<LoginStateUI> = _state.asStateFlow()

    fun fetchAlias(nickname: String) {
        viewModelScope.launch(Dispatchers.IO){
            _state.value = LoginStateUI.Loading
            val result = usecase.invoke(nickname)

            result.fold(
                onSuccess = {
                        user -> _state.value = LoginStateUI.Success(user)
                },
                onFailure = {
                        error -> _state.value = LoginStateUI.Error(message = error.message ?: "Error desconocido")
                }
            )
        }
    }
}