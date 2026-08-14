package com.example.myapp.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myapp.data.InMemoryUserRepository
import com.example.myapp.data.UserRepository

/**
 * 主界面 ViewModel。
 *
 * 持有 UI 状态并通过 [UserRepository] 获取数据，解耦视图与数据层。
 */
class MainViewModel : ViewModel() {

    private val repository: UserRepository = InMemoryUserRepository()

    private val _greeting = MutableLiveData<String>()
    /** 视层可观察的问候文本。 */
    val greeting: LiveData<String> = _greeting

    init {
        loadGreeting()
    }

    /** 从数据层加载用户并生成问候语。 */
    private fun loadGreeting() {
        val user = repository.getCurrentUser()
        _greeting.value = "Hello, ${user.name}!"
    }
}
