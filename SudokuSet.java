import java.util.*;
class SudokuSet {
	int[][][] easyBoards;
	int[][][] mediumBoards;
	int[][][] hardBoards;
	
	int[][][] easySolution;
	int[][][] mediumSolution;
	int[][][] hardSolution;
	
	public SudokuSet() {
		easyBoards = new int[3][9][9];
		mediumBoards = new int[3][9][9];
		hardBoards = new int[3][9][9];
		
		easySolution = new int[3][9][9];
		mediumSolution = new int[3][9][9];
		hardSolution = new int[3][9][9];
		initializeBoards();
}
	
	public void initializeBoards() {
		easyBoards[0] = new int[][] {
			{5,3,0, 6,7,0, 9,1,0},
			{6,0,2, 1,0,5, 3,0,8},
			{0,9,8, 0,4,2, 5,6,0},
			{8,5,0, 7,6,1, 0,2,3},
			{4,0,6, 8,0,3, 7,0,1},
			{7,1,0, 9,2,4, 0,5,6},
			{0,6,1, 5,3,0, 2,8,0},
			{2,0,7, 4,0,9, 6,0,5},
			{0,4,5, 0,8,6, 0,7,9}
			};
			
			
			
			
			
			
			
			
			
			
			easySolution[0] = new int[][] {
			{5,3,4,6,7,8,9,1,2},
			{6,7,2,1,9,5,3,4,8},
			{1,9,8,3,4,2,5,6,7},
			{8,5,9,7,6,1,4,2,3},
			{4,2,6,8,5,3,7,9,1},
			{7,1,3,9,2,4,8,5,6},
			{9,6,1,5,3,7,2,8,4},
			{2,8,7,4,1,9,6,3,5},
			{3,4,5,2,8,6,1,7,9}
			};
			
			
			
			
			
			
			
			
			
			
			
			easyBoards[1] = new int[][] {
				{0,2,3, 4,0,6, 7,8,9},
				{4,0,6, 7,8,0, 1,2,3},
				{7,8,0, 1,2,3, 4,0,6},
				{2,3,4, 0,6,7, 8,9,1},
				{5,6,7, 8,0,1, 2,3,4},
				{8,9,1, 2,3,0, 5,6,7},
				{3,4,5, 6,7,8, 0,1,2},
				{6,7,8, 9,1,2, 3,0,5},
				{9,1,2, 3,4,5, 6,7,0}
				};
				
				
				
				
				easySolution[1] = new int[][] {
				{1,2,3,4,5,6,7,8,9},
				{4,5,6,7,8,9,1,2,3},
				{7,8,9,1,2,3,4,5,6},
				{2,3,4,5,6,7,8,9,1},
				{5,6,7,8,9,1,2,3,4},
				{8,9,1,2,3,4,5,6,7},
				{3,4,5,6,7,8,9,1,2},
				{6,7,8,9,1,2,3,4,5},
				{9,1,2,3,4,5,6,7,8}
				};
			
				easyBoards[2] = new int[][] {
					{1,0,0, 4,5,6, 7,8,0},
					{0,5,6, 7,8,9, 1,0,3},
					{7,8,0, 1,2,3, 0,5,6},
					{2,3,4, 5,0,7, 8,9,1},
					{5,6,7, 8,9,1, 2,0,4},
					{8,9,1, 0,3,4, 5,6,7},
					{3,4,5, 6,7,8, 9,1,0},
					{6,7,8, 9,1,2, 0,4,5},
					{0,1,2, 3,4,5, 6,7,8}
					};
					
					
					
					
					
					easySolution[2] = new int[][] {
					{1,2,3,4,5,6,7,8,9},
					{4,5,6,7,8,9,1,2,3},
					{7,8,9,1,2,3,4,5,6},
					{2,3,4,5,6,7,8,9,1},
					{5,6,7,8,9,1,2,3,4},
					{8,9,1,2,3,4,5,6,7},
					{3,4,5,6,7,8,9,1,2},
					{6,7,8,9,1,2,3,4,5},
					{9,1,2,3,4,5,6,7,8}
					};
					
					mediumBoards[0] = easyBoards[0];
					mediumSolution[0] = easySolution[0];
					mediumBoards[1] = new int[][] {
					{0,0,5, 3,0,0, 0,0,0},
					{8,0,0, 0,0,0, 0,2,0},
					{0,7,0, 0,1,0, 5,0,0},
					{4,0,0, 0,0,5, 3,0,0},
					{0,1,0, 0,7,0, 0,0,6},
					{0,0,3, 2,0,0, 0,8,0},
					{0,6,0, 5,0,0, 0,0,9},
					{0,0,4, 0,0,0, 0,3,0},
					{0,0,0, 0,0,9, 7,0,0}
					};
					mediumSolution[1] = new int[][] {
					{1,4,5,3,2,7,6,9,8},
					{8,3,9,6,5,4,1,2,7},
					{6,7,2,9,1,8,5,4,3},
					{4,9,6,1,8,5,3,7,2},
					{2,1,8,4,7,3,9,5,6},
					{7,5,3,2,9,6,4,8,1},
					{3,6,7,5,4,2,8,1,9},
					{9,8,4,7,6,1,2,3,5},
					{5,2,1,8,3,9,7,6,4}
					};
					
					
					
					
					
					
					mediumBoards[2] = easyBoards[2];
					mediumSolution[2] = easySolution[2];
					hardBoards[0] = mediumBoards[1];
					hardSolution[0] = mediumSolution[1];
					
					
					
					
					
					
					hardBoards[1] = new int[][] {
					{8,0,0, 0,0,0, 0,0,0},
					{0,0,3, 6,0,0, 0,0,0},
					{0,7,0, 0,9,0, 2,0,0},
					{0,5,0, 0,0,7, 0,0,0},
					{0,0,0, 0,4,5, 7,0,0},
					{0,0,0, 1,0,0, 0,3,0},
					{0,0,1, 0,0,0, 0,6,8},
					{0,0,8, 5,0,0, 0,1,0},
					{0,9,0, 0,0,0, 4,0,0}
					};
					hardSolution[1] = new int[][] {
					{8,1,2,7,5,3,6,4,9},
					{9,4,3,6,8,2,1,7,5},
					{6,7,5,4,9,1,2,8,3},
					{1,5,4,2,3,7,8,9,6},
					{3,6,9,8,4,5,7,2,1},
					{2,8,7,1,6,9,5,3,4},
					{5,2,1,9,7,4,3,6,8},
					{4,3,8,5,2,6,9,1,7},
					{7,9,6,3,1,8,4,5,2}
					};
					hardBoards[2] = mediumBoards[0];
					hardSolution[2] = mediumSolution[0];
	}
	public void printBoard(int[][] 	board) {
		for (int i = 0; i < 9; i++) {
			System.out.print("| ");
			for (int j = 0; j < 9; j++) {
				if (board[i][j] == 0)
					System.out.print(". ");
				else
					System.out.print(board[i][j] + " ");
				if ((j + 1) % 3 == 0)
					System.out.print("| ");
			}
			System.out.println();
			if ((i + 1) % 3 == 0)
		}
	}
	public int[][] getBoard(String difficulty, int index) {
		if (difficulty.equalsIgnoreCase("easy")) {
			return easyBoards[index];
		} else if (difficulty.equalsIgnoreCase("medium")) {
			return mediumBoards[index];
		} else {
			return hardBoards[index];
		}
	}
	
	public boolean isValidMove(int[][] board, int row, int col, int num) {
	    for (int i = 0; i < 9; i++) {
	        if (board[row][i] == num) return false;
	    }
	    for (int i = 0; i < 9; i++) {
	        if (board[i][col] == num) return false;
	    }
	    int startRow = row - row % 3;
	    int startCol = col - col % 3;
	    for (int i = startRow; i < startRow + 3; i++) {
	        for (int j = startCol; j < startCol + 3; j++) {
	            if (board[i][j] == num) return false;
	        }
	    }
	    return true;
	}
	public boolean isCorrectMove(String difficulty,
           int boardIndex,
           int row,
           int col,
           int num) {
if (difficulty.equalsIgnoreCase("easy"))
return easySolution[boardIndex][row][col] == num;
if (difficulty.equalsIgnoreCase("medium"))
return mediumSolution[boardIndex][row][col] == num;
return hardSolution[boardIndex][row][col] == num;
}
	public boolean isBoardFull(int[][] board) {
	    for (int i = 0; i < 9; i++) {
	        for (int j = 0; j < 9; j++) {
	            if (board[i][j] == 0) return false;
	        }
	    }
	    return true;
	}
