package com.turis.lab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.turis.lab.ui.screens.NotificationsScreen
import com.turis.lab.ui.state.NotificationsViewModel
import com.turis.lab.ui.theme.AppTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                val vm: NotificationsViewModel = viewModel()
                NotificationsScreen(vm)
            }
        }
    }
}
