package com.example.ucbapp.domain.usecase

import com.example.ucbapp.domain.model.UserModel
import com.example.ucbapp.domain.repository.IGithubRepository

class FindByNickNameUseCase(
    val repository: IGithubRepository
) {
    fun invoke(nickname: String) : Result<UserModel>  {
        return repository.findByNick(nickname)
    }
}