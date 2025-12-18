package com.ghostapps.demo_final

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ghostapps.Items
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.Collections.emptyList

class MainViewModel(context: Context,private val repo: Repository) : ViewModel() {

        private val _news = MutableStateFlow<List<Items>>(emptyList())
        val news: StateFlow<List<Items>> = _news

        init {
            viewModelScope.launch {
                val response = repo.getNews()
                _news.value = response.results
            }
        }
}

