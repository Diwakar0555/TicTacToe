package com.diwakar;


import java.util.Random;
import java.util.Scanner;
class TicTacToe
{
	static char[][] board;
	TicTacToe()
	{
		board=new char[3][3];
		initBoard();
	}
	void initBoard()
	{
		for(int i=0;i<board.length;i++)
		{
			for(int j=0;j<board[i].length;j++)
			{
				board[i][j]=' ';
			}
		}
	}
	static void dispBoard()
	{
		System.out.println("    0   1   2 ");
		System.out.println("  -------------");
		for(int i=0;i<board.length;i++)
		{
			System.out.print(i+" | ");
			for(int j=0;j<board[i].length;j++)
			{
				System.out.print(board[i][j]+ " | ");
			}
			System.out.println();
			System.out.println("  -------------");
		}
	}
	static void placeMark(int row,int col,char mark)
	{
		if(row>=0 && row<=2 && col>=0 && col<=2)
		{
			board[row][col]=mark;
		}
		else
		{
			System.out.println("Invalid Position");
		}
	}
	static boolean checkColWin()
	{
		for(int j=0;j<3;j++)
		{
			if(board[0][j] != ' ' && board[0][j]==board[1][j] && board[1][j]==board[2][j])
			{
				return true;
			}
		}
		return false;
	}
	static boolean checkRowWin()
	{
		for(int i=0;i<board.length;i++)
		{
			if(board[i][0] != ' ' && board[i][0]==board[i][1] && board[i][1]==board[i][2])
			{
				return true;
			}
		}
		return false;
	}
	static boolean checkDiagWin()
	{
		if((board[0][0] != ' ' && board[0][0]==board[1][1] && board[1][1]==board[2][2]) 
				|| (board[0][2] != ' ' && board[0][2]==board[1][1] && board[1][1]==board[2][0]) )
		{
			return true;
		}

		return false;
	}
	static boolean checkDraw()
	{
		for(int i=0;i<board.length;i++)
		{
			for(int j=0;j<board[i].length;j++)
			{
				if(board[i][j]==' ')
					return false;
			}
		}
		return true;
	}
}
abstract class Player
{
	String Name;
	char Mark;
	abstract void makeMove();
	static boolean isValidMove(int row,int col)
	{
		if(row>=0 && row<=2 && col>=0 && col<=2)
		{
			if(TicTacToe.board[row][col]==' ')
			{
				return true;
			}
		}		
		return false;		
	}
}
class HumanPlayer extends Player
{
	HumanPlayer(String Name,char Mark)
	{
		this.Name=Name;
		this.Mark=Mark;
	}
	void makeMove()
	{
		Scanner scan=new Scanner(System.in);
		int row;
		int col;
		do {
			System.out.println("Enter the Row and Column : ");
			row=scan.nextInt();
			col=scan.nextInt();
			System.out.println();
		}
		while(!isValidMove(row, col));
		TicTacToe.placeMark(row, col, Mark);
	}
}
class AIPlayer extends Player
{
	AIPlayer(String Name,char Mark)
	{
		this.Name=Name;
		this.Mark=Mark;
	}
	void makeMove()
	{
		Scanner scan=new Scanner(System.in);
		int row;
		int col;
		do {
			Random r=new Random();
			row=r.nextInt(3);
			col=r.nextInt(3);
		}
		while(!isValidMove(row, col));
		TicTacToe.placeMark(row, col, Mark);
	}

}
public class LaunchGame {
	public static void main(String[] args) {
		TicTacToe t=new TicTacToe();
		Scanner scan=new Scanner(System.in);	
		System.out.print(" For two players 👥 game enter 1  || To play with AI 🤖 enter 2 : " );
		int n=scan.nextInt();
		scan.nextLine();
		System.out.println();
		Player p1=null,p2=null;
		if(n==1)
		{	System.out.print("Enter player 1 name 👤 : ");
			String name1=scan.nextLine();
			System.out.println();
			System.out.print("Enter player 2 name 👤 : ");
			String name2=scan.nextLine();
			System.out.println();
			System.out.println();
			 p1=new HumanPlayer(name1, 'X');
			 p2=new HumanPlayer(name2, 'O');
		}
		else if(n==2)
		{	System.out.print("Enter the player name  👤  : ");
			String name =scan.nextLine();
			System.out.println();
			 p1=new HumanPlayer(name, 'X');
			 p2=new AIPlayer("AI 🤖", 'O');
		}
		Player cp=p1;
		TicTacToe.dispBoard();
		while(true)
		{
			System.out.println();
			System.out.println(cp.Name + " Turn");
			System.out.println();

			cp.makeMove();
			TicTacToe.dispBoard();
			if(TicTacToe.checkColWin() || TicTacToe.checkRowWin() || TicTacToe.checkDiagWin())
			{
				System.out.println(cp.Name + " has won 🏆 ");
				break;
			}
			else if(TicTacToe.checkDraw())
			{
				System.out.println("Game is a draw");
				break;
			}
			else
			{
				if(cp == p1)
				{
					cp = p2;
				}
				else
				{
					cp = p1;
				}
			}
		}

	}

}


