package com.example.remedialucp2.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remedialucp2.BukuApp

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { HomeViewModel(bukuApp().container.repositoriBuku) }
        initializer { EntryViewModel(bukuApp().container.repositoriBuku) }
    }
}

fun CreationExtras.bukuApp(): BukuApp = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as BukuApp)