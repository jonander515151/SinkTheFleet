package tema5;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class HundirLaFlota {
	//static char[][] playerBoard= new char[10][10];
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//tableros para la partida
		char[][] playerBoard= new char[10][10];
		char[][] machineBoard= new char[10][10];
		//tableros por defecto
		char[][] defaultBoard01= new char[10][10];
		char[][] defaultBoard02= new char[10][10];
		char[][] defaultBoard03= new char[10][10];
		char[][] defaultBoard04= new char[10][10];
		//posicion real de los barcos
		char[][] defaultBoardMachine= new char[10][10];
		char[][] defaultBoardPlayer= new char[10][10];
		///variables
		int playReturn=0;
		int playColumn=0;
		int playRow=0;
		int machineDamage=0;
		int playerDamage=0;
		int machineWater=0;
		int playerWater=0;
		int gameRound=0;
		Random r= new Random();
		int rColumn = 0;
		int rRow = 0;
		boolean machineWin = false;
		boolean playerWin = false;
		int controlGame=0;
		//char 45 el guion
		//char X 88
		//char A 65
		//creamos los tableros con guiones
		for (int j = 0; j < playerBoard.length; j++) {
			for (int i = 0; i < playerBoard.length; i++) {
				playerBoard[j][i]=(char)45;
				machineBoard[j][i]=(char)45;
				//tableros por defecto
				defaultBoard01[j][i]=(char)45;
				defaultBoard02[j][i]=(char)45;
				defaultBoard03[j][i]=(char)45;
				defaultBoard04[j][i]=(char)45;
				defaultBoardMachine[j][i]=(char)45;
				defaultBoardPlayer[j][i]=(char)45;
				
		}
		}
		
		//tenemos que rellenar los barcos
		//utilizaría tableros predefinidos para simplificar
		//parte 2 defaultBoard y anotar A o X
		
		//default transatlantico de 4
		for (int i = 0; i < 4; i++) {
			
			defaultBoard01[0][i]=(char)88;
			defaultBoard02[1][i+2]=(char)88;
			defaultBoard03[2][i+1]=(char)88;
			defaultBoard04[3][i+3]=(char)88;
		}
		
		//default carguero de 3
		for (int i = 0; i < 3; i++) {
					
			defaultBoard01[4][i]=(char)88;
			defaultBoard02[5][i+2]=(char)88;
			defaultBoard03[6][i+1]=(char)88;
			defaultBoard04[7][i+3]=(char)88;
		}
				
		//default lancha de 2
		for (int i = 0; i < 2; i++) {
					
			defaultBoard01[i+5][5]=(char)88;
			defaultBoard02[i+6][6]=(char)88;
			defaultBoard03[i+7][7]=(char)88;
			defaultBoard04[i+8][8]=(char)88;
		}	
		//mostramos los barcos
		System.out.println("default 1 y 2");
		printBoard(defaultBoard01, defaultBoard02,true);
		System.out.println("default 3 y 4");
		printBoard(defaultBoard03, defaultBoard04,true);
		
		//usamos el 1 para el player
		defaultBoardMachine=defaultBoard02;
		//usamos el 2 para el machine
		defaultBoardPlayer=defaultBoard01;
		printBoard(playerBoard, machineBoard,false);
		////////////////////////////////////////////////////////////////////////////
		while(controlGame==0) {
			gameRound+=1;
			System.out.println("welcome to sink the fleet,round nº: "+gameRound);
			
			//iniciariamos el while
			//tiramos el player
			System.out.println("Player round");
			playReturn=chooseShot();		
			playColumn=(int)(playReturn/10);
			playRow=(playReturn%10);
			
			System.out.println("column: "+playColumn+" row: "+playRow);
			if(defaultBoardMachine[playColumn][playRow]==(char)88) {
				machineBoard[playColumn][playRow]=(char)88;
			}else {
				machineBoard[playColumn][playRow]=(char)65;
			}
			
			//tira la maquina
			System.out.println("Machine round");
			rColumn=r.nextInt(10);
			rRow=r.nextInt(10);
			System.out.println("column: "+rColumn+" row: "+rRow);
			
			if(defaultBoardPlayer[rColumn][rRow]==(char)88) {
				playerBoard[rColumn][rRow]=(char)88;
			}else {
				playerBoard[rColumn][rRow]=(char)65;
			}
			
			//writeDiagonal(playerBoard);
			printBoard(playerBoard, machineBoard,false);
		
			//parte 3 ganador
			machineDamage = countDamage(machineBoard);
			playerDamage = countDamage(playerBoard);
			System.out.println("Damage in machine board: "+machineDamage);
			System.out.println("Damage in player board: "+playerDamage);
			//validamos ganador
			playerWin = validateWinner(machineBoard,defaultBoardMachine);
			machineWin = validateWinner(playerBoard,defaultBoardPlayer);
			
			if(machineWin) {
				System.out.println("The machine win the game, human fleet goes to the ocean floor");
				controlGame=10;
			}
			else if(playerWin) {
				System.out.println("The player win the game, machine fleet goes to the ocean floor");
				controlGame=10;
			}
			else if(playerWin&&machineWin) {
				System.out.println("both fleets go to the ocean floor");
				controlGame=10;
			}
			else {
				System.out.println("The game continues, hope is with human fleet");
			}
		}
		
	}
	
/////funciones parte 2
	
	//no se usa
	static boolean validatePosition(char[][] gameBoard ,int column,int row) {
		boolean validation =false;
		
			if(gameBoard[column][row]==(char)88) {
				validation=true;
			}
			
		
		//System.out.println("daño: "+counter);
		return validation;
		
	}
	
	//funciona clave
	static boolean validateWinner(char[][] gameBoard, char[][] defaultBoard) {
		int maxDamage=0;
		int countingDamage =0;
		boolean winnerPlayer = false;
		for (int j = 0; j < gameBoard.length; j++) {
			for (int i = 0; i < gameBoard.length; i++) {
				if(gameBoard[j][i]==(char)88) {
					countingDamage+=1;
				}
			
		}}
		
		for (int j = 0; j < defaultBoard.length; j++) {
			for (int i = 0; i < defaultBoard.length; i++) {
				if(defaultBoard[j][i]==(char)88) {
					maxDamage+=1;
				}
			
		}}
		
		if(maxDamage==countingDamage) {
			winnerPlayer=true;
		}else {
			winnerPlayer=false;
		}
	
		return winnerPlayer;
		
	}
	//prueba
	static void writeDiagonal(char[][] gameBoard) {
		int maxDamage=0;
		int countingDamage =0;
		boolean winnerPlayer = false;
		for (int j = 0; j < gameBoard.length; j++) {
			for (int i = 0; i < gameBoard.length; i++) {
				if(j==i) {
					gameBoard[j][i]=(char)53;
				}
		}}
	}
	
	/////funciones parte 1
	static int chooseShot() {
		int columnaTiro =0;
		int filaTiro =0;
		int colunaFila =0;
		System.out.println("choose column");
		columnaTiro=pideNumero();
		System.out.println("choose row");
		filaTiro=pideNumero();
		colunaFila=(columnaTiro-1)*10+(filaTiro-1);
		return colunaFila;
	}
	
	static void printBoard(char[][] playerBoard,char[][] machineBoard, boolean defaultBoard) {
		String guion = "-";
		String guionRepeat =guion.repeat(65);
		System.out.println(guionRepeat);
		String emptyString="";
		String playerB="";
		String machineB="";
		if(defaultBoard) {
			playerB="Default board";
			machineB="Default board";
		}else {
			playerB="Player board";
			machineB="Machine board";
		}
		
		System.out.printf("%8s %-32s %-20s %n",emptyString,playerB,machineB);
		for (int i = 0; i < playerBoard.length; i++) {
			
			System.out.println(Arrays.toString(playerBoard[i])+"     "+Arrays.toString(machineBoard[i]));
		}
	}
	
	static int countDamage(char[][] gameBoard) {
		int counter =0;
		for (int j = 0; j < gameBoard.length; j++) {
			for (int i = 0; i < gameBoard.length; i++) {
				if(gameBoard[j][i]==(char)88) {
					counter+=1;
				}
			}
		}
		//System.out.println("daño: "+counter);
		return counter;
		
	}
	
	static int countWater(char[][] gameBoard) {
		int counter =0;
		for (int j = 0; j < gameBoard.length; j++) {
			for (int i = 0; i < gameBoard.length; i++) {
				if(gameBoard[j][i]==(char)65) {
					counter+=1;
				}
			}
		}
		System.out.println("water: "+counter);
		return counter;
	}
	
	static int pideNumero(){
        Scanner s = new Scanner(System.in);
        int eleccionMenu=0;
        int opcionCorrecta=0;
        while (opcionCorrecta==0) {
            System.out.println("enter a number please");
            try {
                eleccionMenu = s.nextInt();
                if(eleccionMenu>=1 && eleccionMenu<=10) {
                	 opcionCorrecta = 10;
                }
                else {System.out.println("a number between 1 and 10");}
               
            } catch (InputMismatchException e) {
                System.out.println("Error, introduce a number, letter NO");
                System.out.println("-".repeat(30));
                s.next();
            }
        }

        return eleccionMenu;

    }

}
