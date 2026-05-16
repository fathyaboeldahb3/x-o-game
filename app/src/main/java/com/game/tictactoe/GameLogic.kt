package com.game.tictactoe

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class Cell {
    X, O, EMPTY
}

enum class GameState {
    PLAYING, X_WON, O_WON, DRAW
}
