import java.util.*;
import java.io.*;
public class game {
   static ArrayList<userAccounts> users = new ArrayList<>();
   static Scanner sc = new Scanner(System.in);
   public static void main(String[] args) {
       System.out.println(" Sudoku !!");
       userAccounts currentUser = login();
       System.out.println("Welcome, " + currentUser.getUsername() + "!");
       SudokuSet set = currentUser.getSudokuSet();
       System.out.print("Please choose a difficulty level (easy/medium/hard) ");
       String difficulty = sc.nextLine();
       System.out.print("Choose board index (0-2): ");
       int index = sc.nextInt();
       int[][] board = set.getBoard(difficulty, index);
       playGame(board, set, difficulty, index);    }
   public static userAccounts login() {
       System.out.print("Enter your username: ");
       String name = sc.nextLine();
       loadUsers();
       for (userAccounts u : users) {
           if (u.getUsername().equals(name)) {
               System.out.println("User found. Logging in...");
               return u;
           }
       }
       System.out.println("New user. Creating account...");
       userAccounts newUser = new userAccounts(name);
       users.add(newUser);
       saveUsers();
       return newUser;
   }
   public static void playGame(int[][] board,
           SudokuSet set,
           String difficulty,
           int index) {
int mistakes = 0;
while (true) {
set.printBoard(board);
System.out.println("Enter row col number (0-8 0-8 1-9)");
System.out.println("Enter -1 to quit");
System.out.println("Enter -2 to erase a number");
int row = sc.nextInt();
if (row == -1) {
break;
}
if (row == -2) {
System.out.println("Enter row and column numbers to erase");
int eraseRow = sc.nextInt();
int eraseCol = sc.nextInt();
board[eraseRow][eraseCol] = 0;
System.out.println("Number deleted.");
continue;
}
int col = sc.nextInt();
int num = sc.nextInt();
if (board[row][col] != 0) {
System.out.println("Spot already filled, error!");
continue;
}
if (set.isValidMove(board,row,col,num)
&& set.isCorrectMove(
   difficulty,
   index,
   row,
   col,
   num)) {
board[row][col] = num;
System.out.println("Move accepted!");
} else {
mistakes++;
System.out.println(
"Wrong move! Mistakes: "
+ mistakes);
}
if (set.isBoardFull(board)) {
System.out.println("Finished!");
set.printBoard(board);
break;
}
}
}
   public static void saveUsers() {
       try {
           PrintWriter pw = new PrintWriter("users.txt");
           for (userAccounts u : users) {
               pw.println(u.getUsername());
           }
           pw.close();
       } catch (Exception e) {
           System.out.println("Error saving users.");
       }
   }
   public static void loadUsers() {
       users.clear();
       try {
           File file = new File("users.txt");
           if (!file.exists()) return;
           Scanner fileScanner = new Scanner(file);
           while (fileScanner.hasNextLine()) {
               String name = fileScanner.nextLine();
               users.add(new userAccounts(name));
           }
           fileScanner.close();
       } catch (Exception e) {
           System.out.println("Error loading users.");
       }
   }
