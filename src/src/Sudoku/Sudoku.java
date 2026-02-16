package Sudoku;

import java.util.ArrayList;
import java.util.List;

class Node {
    int row;
    int column;
    int data;
}

class SudokuCreator {
    List<List<Node>> rows = new ArrayList<>();
    List<List<Node>> columns = new ArrayList<>();
    List<List<Node>> boxes = new ArrayList<>();

    List<Node> getRow(int row){
        return rows.get(row);
    }

    List<Node> getColumn(int column){
        return columns.get(column);
    }

    List<Node> getBox(int box){
        return boxes.get(box);
    }

    boolean validateBox(int boxNo){
        return false;
    }

    boolean validateRow(int rowNo){
        List<Node> row = rows.get(rowNo);
        for(int i = 0; i < 9; i++){

        }
        return false;
    }

    boolean validateColumn(int col){
        return false;
    }

    void createSudokuProblem(){
        // create 9 empty rows and columns and boxes
        // generate a random number for first row and insert it
        // validate all the rules for rows, columns and boxes
        // If validated move on to next else generate a random number again
        // Do this for all 9 rows and for each row all 9 columns
    }
}

public class Sudoku {
    public static void main(String[] args) {

    }
}
