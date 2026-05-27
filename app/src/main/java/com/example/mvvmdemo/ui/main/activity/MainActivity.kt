package com.example.mvvmdemo.ui.main.activity

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mvvmapp.databinding.ActivityMainBinding
import com.example.mvvmdemo.ui.main.adapter.TodoAdapter
import com.example.mvvmdemo.ui.main.viewmodel.MainViewModel
import com.example.mvvmdemo.uistate.UiState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityMainBinding

    private val viewModel:
            MainViewModel by viewModels()

    private val todoAdapter by lazy {
        TodoAdapter()
    }

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        binding =
            ActivityMainBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        setupRecyclerView()

        observeUiState()

        setupSwipeRefresh()
    }

    private fun setupRecyclerView() {

        binding.recyclerView.apply {

            layoutManager =
                LinearLayoutManager(
                    this@MainActivity
                )

            adapter = todoAdapter
        }
    }

    private fun observeUiState() {

        lifecycleScope.launch {

            repeatOnLifecycle(
                Lifecycle.State.STARTED
            ) {

                viewModel.uiState.collect { uiState ->

                    when (uiState) {

                        is UiState.Loading -> {

                            showLoading()
                        }

                        is UiState.Success -> {

                            showTodos(
                                uiState.data
                            )
                        }

                        is UiState.Error -> {

                            showError(
                                uiState.message
                            )
                        }
                    }
                }
            }
        }
    }

    private fun showLoading() {

        binding.swipeRefresh
            .isRefreshing = true
    }

    private fun showTodos(
        todos: List<com.example.mvvmdemo.data.local.database.model.TodoEntity>
    ) {

        binding.swipeRefresh
            .isRefreshing = false

        binding.recyclerView.visibility =
            View.VISIBLE

        todoAdapter.submitList(todos)
    }

    private fun showError(
        message: String
    ) {

        binding.swipeRefresh
            .isRefreshing = false

        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun setupSwipeRefresh() {

        binding.swipeRefresh
            .setOnRefreshListener {

                viewModel.refreshTodos()
            }
    }
}