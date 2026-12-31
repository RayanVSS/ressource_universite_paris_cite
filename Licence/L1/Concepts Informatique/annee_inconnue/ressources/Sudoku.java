import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Sudoku {

    public static int[][] readSudokuFromFile(String filePath) {
        int[][] sudoku = new int[9][9];
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            for (int i = 0; i < 9; i++) {
                line = br.readLine();
                for (int j = 0; j < 9; j++) {
                    if (line.charAt(j) == '.') {
                        sudoku[i][j] = 0;
                    } else {
                        sudoku[i][j] = Character.getNumericValue(line.charAt(j));
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sudoku;
    }

    public static void afficheSudoku(int[][] sudoku) {
        System.out.println("┌───────┬───────┬───────┐");
        for (int i = 0; i < 9; i++) {
            System.out.print("│ ");
            for (int j = 0; j < 9; j++) {
                if (sudoku[i][j] == 0) {
                    System.out.print("· ");
                } else {
                    System.out.print(sudoku[i][j] + " ");
                }
                if (j % 3 == 2) {
                    System.out.print("│ ");
                }
            }
            System.out.println();
            if (i == 2 || i == 5) {
                System.out.println("├───────┼───────┼───────┤");
            }
            if (i == 8) {
                System.out.println("└───────┴───────┴───────┘");
            }
        }
    }

    public static void resoudre(int[][] sudoku) {
        // Objectif : résoudre une grille de sudoku.
        // Le sudoku donné en entrée est une grille de taille 9x9
        // Les cases vides ont la valeur 0.
    }
    
    public static void main(String[] args) {
        int[][] sudoku = readSudokuFromFile("sudoku1.txt");
        afficheSudoku(sudoku);
        resoudre(sudoku);
    }

}