package Array;

import java.util.Scanner;

public class MatrixCalculator {

    // method for input matrix
    public static int[][] inputMatrix(Scanner scanner, int rows, int cols, String Namematrix){
        int[][] matrix=new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Enter " + Namematrix + "[" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextInt();
            }
        }
        return matrix;
    }
    //method display
    public static void display(int[][] matrix){
        if(matrix==null) return;   // for when it null
        for( int i=0; i< matrix.length; i++){  // loop row
            for (int j=0; j<matrix[i].length; j++){//loop columns
                System.out.print("[" + matrix[i][j] +"]" + "\t");
            }
            System.out.println();
        }
        System.out.println("---------------");
    }

    //method add matrices
    public static int[][] addmatrix(int[][] a, int[][] b){
        int rows= a.length;
        int cols=a[0].length;
        int [][] result=new int[rows][cols];
        for (int i=0; i<rows; i++ ){
            for(int j=0; j<cols; j++){
                result[i][j]=a[i][j] + b[i][j];
            }
        }
        return result;
    }

    // method Subtraction matrix
    public static int[][] subtractmatrix(int[][] a, int[][] b){
        int rows=a.length;
        int cols=a[0].length;
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }
        return result;
    }

    // Multiplication
    public static int[][] multiplication(int[][]a, int[][] b){
        int Arow=a.length;
        int Acol=a[0].length;
        int Bcol=b[0].length;
        int[][] result=new int[Arow][Bcol];
        for (int i=0; i<Arow; i++) {
            for (int j = 0; j < Bcol; j++) {
                for (int k = 0; k < Acol; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    // transpose
    public static int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int[][] transposed = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }
        return transposed;
    }


    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter rows and cols of Matrix fo Calculate ");
        System.out.println("Enter number of cols: ");
        int rows=scanner.nextInt();
        System.out.println("Enter number of rows: ");
        int cols=scanner.nextInt();

        //input value
        System.out.println("Input value of Matrix A");
        int[][] matrixA=inputMatrix(scanner,rows,cols, "A");

        System.out.println("Input value of Matrix B");
        int[][] matrixB=inputMatrix(scanner,rows,cols, "B");


        System.out.println("Matrix A: ");
        display(matrixA);
        //display matrix B
        System.out.println("Matrix B: ");
        display(matrixB);

        // Addition
        System.out.println("Addition A + B: ");
        int[][] sum= addmatrix(matrixA,matrixB);
        display(sum);

        // subtract
        System.out.println("Subtract A - B: ");
        int[][] sub=subtractmatrix(matrixA,matrixB);
        display(sub);

        // multiplyMatrices
        System.out.println("Multiply A * B: ");
        int[][] multi=multiplication(matrixA,matrixB);
        display(multi);

        //transpose
        System.out.println("Transpose Matrix A: ");
        int[][] tran=transposeMatrix(matrixA);
        display(matrixA);
        display(tran);
    }

}

