package TicTacToe;

import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    public static Character[][] matrix = new Character[3][3];
    public static int count = 0;
    public static Scanner sc = new Scanner(System.in);
    public static boolean chance = false;
    public static String winner;
    public static boolean win = false;

    static void personChance() {
        System.out.println("Enter your row no from 0 to 2");
        int row = sc.nextInt();
        System.out.println("Enter your col no from 0 to 2");
        int column = sc.nextInt();

        if(matrix[row][column] != '.'){
            System.out.println("This is already marked");
            personChance();
        } else {
            matrix[row][column] = 'O';
        }
    }

    static void cpuChance(){
        System.out.println("Cpu Chance");
        Random rand = new Random();
        int row, column;
        do {
            row = rand.nextInt(3);
            column = rand.nextInt(3);
        } while(matrix[row][column] != '.');
        matrix[row][column] = 'X';
    }

    static boolean checkResult(){
        Character[] flatten = new Character[9];
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                flatten[i * 3 + j] = matrix[i][j];
            }
        }

        int[] first = {0, 0, 0, 1, 2, 3, 6, 2};
        int[] second = {1, 3, 4, 4, 5, 4, 7, 4};
        int[] third = {2, 6, 8, 7, 8, 5, 8, 6};

        for(int i = 0; i < 8; i++){
            if(flatten[first[i]] == flatten[second[i]] && flatten[second[i]] == flatten[third[i]]){
                if(flatten[first[i]] == 'O') {
                    winner = "human";
                    return true;
                }
                else if(flatten[first[i]] == 'X') {
                    winner = "cpu";
                    return true;
                }
            }
        }
        return false;
    }

    static void printMatrix(){
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main() {
        System.out.println("Tic Tac Toe");
        for(int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = '.';
            }
        }

        printMatrix();
        while(count != 9) {
            if (!chance) {
                personChance();
            } else {
                cpuChance();
            }
            count++;
            chance = !chance;
            printMatrix();
            if(checkResult()) {
                System.out.println("Winner is: " + winner);
                win = true;
                System.exit(0);
            }
        }

        if(!win) System.out.println("Game was a Tie");
    }
}
