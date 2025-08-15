package com.trungchau.demorecyclerview.screens.basic

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class BasicViewModel : ViewModel() {
    private val _items = MutableLiveData<List<String>>()
    val items: LiveData<List<String>> get() = _items

    fun loadData() {
        // Tải dữ liệu mẫu cho RecyclerView
        _items.value = List(20) { i -> "Item #${i + 1}" }
    }
}