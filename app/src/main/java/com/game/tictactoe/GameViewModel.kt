package com.game.tictactoe

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GameViewModel : ViewModel() {
    private val _boardState = MutableStateFlow(List(9) { Cell.EMPTY })
    val boardState: StateFlow<List<Cell>> = _boardState.asStateFlow()

    private val _gameStateFlow = MutableStateFlow(GameState.PLAYING)
    val gameStateFlow: StateFlow<GameState> = _gameStateFlow.asStateFlow()

    private val _currentPlayerFlow = MutableStateFlow(Cell.X)
    val currentPlayerFlow: StateFlow<Cell> = _currentPlayerFlow.asStateFlow()

    private val _moveCountFlow = MutableStateFlow(0)
    val moveCountFlow: StateFlow<Int> = _moveCountFlow.asStateFlow()

    fun playMove(index: Int) {
        if (_boardState.value[index] != Cell.EMPTY || _gameStateFlow.value != GameState.PLAYING) return

        val newBoard = _boardState.value.toMutableList()
        newBoard[index] = _currentPlayerFlow.value
        _boardState.value = newBoard
        _moveCountFlow.value += 1

        if (checkWin(newBoard, _currentPlayerFlow.value)) {
            _gameStateFlow.value = if (_currentPlayerFlow.value == Cell.X) GameState.X_WON else GameState.O_WON
        } else if (newBoard.none { it == Cell.EMPTY }) {
            _gameStateFlow.value = GameState.DRAW
        } else {
            _currentPlayerFlow.value = if (_currentPlayerFlow.value == Cell.X) Cell.O else Cell.X
        }
    }

    private fun checkWin(board: List<Cell>, player: Cell): Boolean {
        val winPatterns = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // Rows
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // Cols
            listOf(0, 4, 8), listOf(2, 4, 6)             // Diagonals
        )
        return winPatterns.any { pattern ->
            pattern.all { board[it] == player }
        }
    }

    fun resetGame() {
        _boardState.value = List(9) { Cell.EMPTY }
        _gameStateFlow.value = GameState.PLAYING
        _currentPlayerFlow.value = Cell.X
        _moveCountFlow.value = 0
    }

    fun performElementRemoval() {
        val occupiedIndices = _boardState.value.indices.filter { _boardState.value[it] != Cell.EMPTY }
        if (occupiedIndices.isNotEmpty()) {
            val randomIndex = occupiedIndices.random()
            val newBoard = _boardState.value.toMutableList()
            newBoard[randomIndex] = Cell.EMPTY
            _boardState.value = newBoard
            _gameStateFlow.value = GameState.PLAYING
        }
    }

    fun performPositionSwap() {
        val newBoard = _boardState.value.toMutableList()
        val indices = (0..8).shuffled()
        val idx1 = indices[0]
        val idx2 = indices[1]
        val temp = newBoard[idx1]
        newBoard[idx1] = newBoard[idx2]
        newBoard[idx2] = temp
        _boardState.value = newBoard
        
        // Re-check game state after swap
        if (checkWin(newBoard, Cell.X)) _gameStateFlow.value = GameState.X_WON
        else if (checkWin(newBoard, Cell.O)) _gameStateFlow.value = GameState.O_WON
        else if (newBoard.none { it == Cell.EMPTY }) _gameStateFlow.value = GameState.DRAW
        else _gameStateFlow.value = GameState.PLAYING
    }
}
