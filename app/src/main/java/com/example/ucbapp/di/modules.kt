package com.example.ucbapp.di

import com.example.ucbapp.data.repository.GithubRepository
import com.example.ucbapp.domain.repository.IGithubRepository
import com.example.ucbapp.domain.usecase.FindByNickNameUseCase
import com.example.ucbapp.presentation.github.GithubViewModel
import org.koin.dsl.module
import org.koin.androidx.viewmodel.dsl.viewModel


val appModule = module {
    single <IGithubRepository>{ GithubRepository() }
    factory { FindByNickNameUseCase(get()) }
    viewModel { GithubViewModel(get()) }
}