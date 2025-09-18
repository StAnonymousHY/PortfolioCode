package model;

import java.util.Random;

/* This class must extend Game */
public class ClearCellGame  extends Game{
	
	private Random ram;
	private int strategy;
	private int score;
	private boolean isGameOver;

	public ClearCellGame(int maxRows, int maxCols, Random ram, int strategy) {
		super(maxRows, maxCols);
		this.ram = ram;
		this.strategy = strategy;
		score = 0;
		isGameOver = false;
	}

	@Override
	public boolean isGameOver() {
		return isGameOver;
	}

	@Override
	public int getScore() {
		return score;
	}

	@Override
	public void nextAnimationStep() {
		for(int i = 0 ; i < board[0].length ; i++)
			if(board[board.length-1][i] != BoardCell.EMPTY)
			{
				isGameOver = true;
				return;
			}
		BoardCell[][] newBoard = new BoardCell[maxRows][maxCols];
		for(int i = 0 ; i < newBoard.length ; i++)
			for(int j = 0 ; j < newBoard[0].length ; j++)
				newBoard[i][j] = BoardCell.EMPTY;
		for(int i = 0 ; i < maxCols ; i++)
			newBoard[0][i] = BoardCell.getNonEmptyRandomBoardCell(ram);
		for(int i = 0 ; i < maxRows-1 ; i++)
				newBoard[i+1] = board[i];
		board = newBoard;
	}

	@Override
	public void processCell(int rowIndex, int colIndex) {
		if(isGameOver())
			return;
		BoardCell BC = board[rowIndex][colIndex];
		if(BC == BoardCell.EMPTY)
			return;
		int row = rowIndex+1;
		int col = colIndex;
		while(row<board.length && board[row][col] == BC)
		{
			board[row][col] = BoardCell.EMPTY;
			row++;
			score++;
		}
		row = rowIndex-1;
		col = colIndex;
		while(row>=0 && board[row][col] == BC)
		{
			board[row][col] = BoardCell.EMPTY;
			row--;
			score++;
		}
		
		row = rowIndex;
		col = colIndex+1;
		while(col<board[0].length && board[row][col] == BC)
		{
			board[row][col] = BoardCell.EMPTY;
			col++;
			score++;
		}
		row = rowIndex;
		col = colIndex-1;
		while(col>=0 && board[row][col] == BC)
		{
			board[row][col] = BoardCell.EMPTY;
			col--;
			score++;
		}
		
		row = rowIndex+1;
		col = colIndex+1;
		while(col<board[0].length && row<board.length && board[row][col] == BC)
		{
			board[row][col] = BoardCell.EMPTY;
			row++;
			col++;
			score++;
		}
		row = rowIndex-1;
		col = colIndex-1;
		while(col>=0 && row>=0 && board[row][col] == BC)
		{
			board[row][col] = BoardCell.EMPTY;
			row--;
			col--;
			score++;
		}
		
		row = rowIndex-1;
		col = colIndex+1;
		while(col<board[0].length && row>=0 && board[row][col] == BC)
		{
			board[row][col] = BoardCell.EMPTY;
			row--;
			col++;
			score++;
		}
		row = rowIndex+1;
		col = colIndex-1;
		while(col>=0 && row<board.length && board[row][col] == BC)
		{
			board[row][col] = BoardCell.EMPTY;
			row++;
			col--;
			score++;
		}
		
		board[rowIndex][colIndex] = BoardCell.EMPTY;
		
		BoardCell[][] newBoard = new BoardCell[maxRows][maxCols];
		for(int i = 0 ; i < newBoard.length ; i++)
			for(int j = 0 ; j < newBoard[0].length ; j++)
				newBoard[i][j] = BoardCell.EMPTY;
		int cnt = 0;
		for(int i = 0 ; i < maxRows ; i++)
			for(int j = 0 ; j < maxCols ; j++)
				if(!(board[i][j].getName().equals(BoardCell.EMPTY.getName())))
				{
					newBoard[cnt] = board[i];
					cnt++;
					break;
				}
		score++;
		board = newBoard;
	}

}