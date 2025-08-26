package com.example.ucbapp.data.repository

import com.example.ucbapp.domain.model.UserModel
import com.example.ucbapp.domain.repository.IGithubRepository

class GithubRepository: IGithubRepository {
    override fun findByNick(value: String): Result<UserModel> {
        return Result.success(UserModel("anthnyOnt", "https://avatars.githubusercontent.com/u/874321?v=4"))
    }
}