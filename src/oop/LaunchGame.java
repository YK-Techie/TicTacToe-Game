package oop;
import java.util.*;

class TicTacToe{
	static char[][] Board;
	
    public TicTacToe() {
    	Board = new char[3][3];
    	initBoard();
    }
    void initBoard() {
    	for(int i=0; i<Board.length; i++) {
    		for(int j=0; j<Board[i].length; j++) {
    			Board[i][j]=' ';
    		}
    	}
    }
    static void dispBoard() {
    	System.out.println("-------------");
    	for(int i=0; i<Board.length; i++)
    	   {
    	  	   System.out.print("| ");
    		for(int j=0; j<Board[i].length; j++) {
    			System.out.print(Board[i][j] + " | ");
    		}
    		System.out.println();
    		System.out.println("-------------");
    		}
    }
    static void placeMark(int row ,int col, char mark) {
    	if(row >=0 && row<=2 && col >=0 && col <=2) {
    		Board[row][col] = mark;
    	}
    	else {
    		System.out.println("Invali Position");
    	}
    }
    static boolean checkColWin() {
    	for(int j=0; j<=2; j++) {
    		if(Board[0][j]!=' ' && Board[0][j] == Board[1][j] && Board[1][j] == Board[2][j]) {
    			return true;
    		}
    	}
    	return false;
    }
    static boolean checkRowWin() {
    	for(int i=0; i<=2; i++) {
    		if(Board[i][0]!=' ' && Board[i][0] == Board[i][1] && Board[i][1] == Board[i][2]) {
    			return true;
    		}
    	}
    	return false;
    }
    static boolean checkDiagWin() {
    	if (Board[0][0] != ' ' &&  Board[0][0] == Board[1][1] && Board[1][1] == Board[2][2] || Board[0][2] != ' ' && Board[0][2] == Board[1][1] && Board[1][1] == Board[2][0]) {
    		return true;
    	}
    	else {
    		return false;
    	}
    }
    
   static boolean checkDraw() {
	   for(int i=0 ; i <=2 ; i++) {
		   for(int j=0 ; j<=2 ; j++) {
			   if(Board[i][j] == ' ') {
				   return false;
			   }
		   }
	   }
	   return true;
   }
}

abstract class Player{
	String name;
	char mark;
	
	abstract void makeMove();
	
	boolean isValid(int row, int col) {
		if(row >=0 && row <=2 && col >=0 && col <=2) {
			if(TicTacToe.Board[row][col] == ' ') {
				return true;
			}
		}
		return false;
	}
}

class HumanPlayer extends Player{
	
	
	HumanPlayer(String name , char mark){
		this.name = name;
		this.mark = mark;
	}
	
	void makeMove() {
		Scanner scan = new Scanner(System.in);
		int row, col;
		do {
		   System.out.println("Enter the row and col:");
		   row = scan.nextInt();
		   col = scan.nextInt();
		}while(!isValid(row,col));
			TicTacToe.placeMark(row,col,mark);
	}
	
	
}

class AIPlayer extends Player{
	
	AIPlayer(String name , char mark){
		this.name = name;
		this.mark = mark;
	}
	
	void makeMove() {
		
		int row, col;
		do {
		  Random r = new Random();
		  row = r.nextInt(3);
		  col = r.nextInt(3);
		}while(!isValid(row,col));
			TicTacToe.placeMark(row,col,mark);
	}
}

public class LaunchGame {
       public static void main(String args[]) {
    	   TicTacToe t = new TicTacToe();
    	  HumanPlayer p1 = new HumanPlayer("Queen" , 'X');
    	  AIPlayer p2 = new AIPlayer("AI" , 'O');
    	  Player cp;
    	  cp = p1;
    	  while(true) {
    		  System.out.println(cp.name+"'s turn");
        	  cp.makeMove();
        	  TicTacToe.dispBoard();
        	  if(TicTacToe.checkColWin() || TicTacToe.checkDiagWin() || TicTacToe.checkRowWin()) {
        		  System.out.println(cp.name + " has won");
        		  break;
        	  }
        	  else if(TicTacToe.checkDraw()){
        		  System.out.println("Game is draw.....");
        		  break;
        	  }
        	  else {
        	      if(cp == p1) {
        	    	  cp = p2;
        	      }
        	      else {
        	    	  cp = p1;
        	      }
    	  }
    	  
       }
}
}
