package com.example.myapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.myapp.databinding.ActivityMainBinding
import com.example.myapp.ui.MainViewModel

/**
 * 应用主入口 Activity。
 *
 * 负责绑定布局、初始化 [MainViewModel] 并观察 UI 状态。
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MainViewModel::class.java]

        observeUiState()
    }

    /** 订阅 ViewModel 暴露的 UI 状态，并在数据变化时更新视图。 */
    private fun observeUiState() {
        viewModel.greeting.observe(this) { message ->
            binding.greetingText.text = message
        }
    }
}
