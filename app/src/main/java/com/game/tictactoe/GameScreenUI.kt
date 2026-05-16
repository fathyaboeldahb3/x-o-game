package com.game.tictactoe

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun GameScreen(viewModel: GameViewModel) {
    val boardState by viewModel.boardState.collectAsState()
    val gameState by viewModel.gameStateFlow.collectAsState()
    val currentPlayer by viewModel.currentPlayerFlow.collectAsState()
    val moveCount by viewModel.moveCountFlow.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF1a1a2e)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            GameHeader()
            
            GameStatusPanel(gameState, currentPlayer)
            
            GameBoard(
                board = boardState,
                onCellClick = { index ->
                    if (gameState == GameState.PLAYING) {
                        viewModel.playMove(index)
                    }
                }
            )
            
            MoveCounter(moveCount)
            
            AnimatedVisibility(
                visible = gameState != GameState.PLAYING,
                enter = fadeIn() + scaleIn()
            ) {
                SpecialActionButtons(
                    gameState = gameState,
                    onRemovalClick = { viewModel.performElementRemoval() },
                    onSwapClick = { viewModel.performPositionSwap() }
                )
            }
            
            ResetButton(onReset = { viewModel.resetGame() })
        }
    }
}

@Composable
fun GameHeader() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(top = 20.dp)
    ) {
        Text(
            text = "TIC TAC TOE",
            fontSize = 42.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF00d4ff),
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Advanced Edition",
            fontSize = 14.sp,
            color = Color(0xFF888888),
            fontFamily = FontFamily.Monospace
        )
    }
}

@Composable
fun GameStatusPanel(gameState: GameState, currentPlayer: Cell) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF16213e))
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        when (gameState) {
            GameState.PLAYING -> {
                Text(
                    text = "Current Player: ${if (currentPlayer == Cell.X) "X" else "O"}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (currentPlayer == Cell.X) Color(0xFF00ff88) else Color(0xFFff006e),
                    fontFamily = FontFamily.Monospace
                )
            }
            GameState.X_WON -> {
                Text(
                    text = "🎉 X WINS! 🎉",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF00ff88),
                    fontFamily = FontFamily.Monospace
                )
            }
            GameState.O_WON -> {
                Text(
                    text = "🎉 O WINS! 🎉",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFff006e),
                    fontFamily = FontFamily.Monospace
                )
            }
            GameState.DRAW -> {
                Text(
                    text = "⚡ IT'S A DRAW! ⚡",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFffd60a),
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

@Composable
fun GameBoard(board: List<Cell>, onCellClick: (Int) -> Unit) {
    Box(
        modifier = Modifier
            .size(320.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(Color(0xFF0f3460))
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (row in 0..2) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for (col in 0..2) {
                        val index = row * 3 + col
                        GameCell(
                            cell = board[index],
                            onClick = { onCellClick(index) },
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GameCell(cell: Cell, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF1a1a2e))
            .shadow(8.dp, RoundedCornerShape(12.dp))
            .clickable(enabled = cell == Cell.EMPTY) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        when (cell) {
            Cell.X -> {
                Text(
                    text = "X",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF00ff88),
                    fontFamily = FontFamily.Monospace
                )
            }
            Cell.O -> {
                Text(
                    text = "O",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFff006e),
                    fontFamily = FontFamily.Monospace
                )
            }
            Cell.EMPTY -> {
                Text(
                    text = "•",
                    fontSize = 32.sp,
                    color = Color(0xFF666666),
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

@Composable
fun MoveCounter(moveCount: Int) {
    Text(
        text = "Moves: $moveCount",
        fontSize = 16.sp,
        color = Color(0xFF00d4ff),
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace
    )
}

@Composable
fun SpecialActionButtons(
    gameState: GameState,
    onRemovalClick: () -> Unit,
    onSwapClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (gameState == GameState.DRAW) {
            Button(
                onClick = onRemovalClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFffd60a)
                ),
                shape = RectangleShape
            ) {
                Text(
                    text = "Remove Random Element",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1a1a2e),
                    fontFamily = FontFamily.Monospace
                )
            }
        }

        if (gameState == GameState.X_WON || gameState == GameState.O_WON) {
            Button(
                onClick = onSwapClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .clip(RoundedCornerShape(12.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00d4ff)
                ),
                shape = RectangleShape
            ) {
                Text(
                    text = "Swap Random Positions",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1a1a2e),
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}

@Composable
fun ResetButton(onReset: () -> Unit) {
    Button(
        onClick = onReset,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(12.dp)),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFff006e)
        ),
        shape = RectangleShape
    ) {
        Text(
            text = "NEW GAME",
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            fontFamily = FontFamily.Monospace
        )
    }
}
