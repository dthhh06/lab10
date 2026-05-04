package com.dieuthao.lab10.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.dieuthao.lab10.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ItemViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.getDB(app).dao()

    val items = dao.getAll().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(),
        emptyList()
    )

    fun addItem(name: String, price: Double, quantity: Int) {
        viewModelScope.launch {
            dao.insert(Item(name = name, price = price, quantity = quantity))
        }
    }

    fun deleteItem(item: Item) {
        viewModelScope.launch {
            dao.delete(item)
        }
    }
}