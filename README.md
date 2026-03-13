# Java-Sudoku-game
A console-based Sudoku game built with Java where players can solve a 9×9 Sudoku puzzle interactively. The program checks each move to ensure it follows Sudoku rules and prevents invalid placements. 
Features 
Interactive console gameplay  
Sudoku rule validation 
9×9 grid display  
User input handling

<!DOCTYPE html>
<html>
<head>
<title>Sudoku Game</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<h2>Sudoku Game</h2>
<div id="board"></div>

<script src="script.js"></script>
</body>
</html>
#board {
    display: grid;
    grid-template-columns: repeat(9, 40px);
    width: 360px;
}

input {
    width: 38px;
    height: 38px;
    text-align: center;
    font-size: 18px;
}
const board = document.getElementById("board");

for (let i = 0; i < 81; i++) {
    let cell = document.createElement("input");
    cell.setAttribute("type", "number");
    cell.setAttribute("min", "1");
    cell.setAttribute("max", "9");
    board.appendChild(cell);
}
