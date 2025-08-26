package com.example.ucbapp.domain.repository

import com.example.ucbapp.domain.model.UserModel

interface IGithubRepository {
    fun findByNick(value: String): Result<UserModel>
}