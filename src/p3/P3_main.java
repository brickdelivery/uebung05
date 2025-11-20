package p3;

public class P3_main {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        //a
        /*
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[i].length; j++)
                matrix[i][j]++;
         */

        //b
        int sum = 0;
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[i].length; j++)
                sum += matrix[i][j];
        System.out.println(sum);

        //c
        int[][] newMatrix = new int[matrix.length][matrix[0].length]; // neue leere matrix
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                newMatrix[j][matrix.length-1-i] = matrix[i][j];
                //System.out.print(matrix[i][j] + " ");
            }
        }
        System.out.println();
        // in richtiger reihenfolge durchlaufen
        /*
        for (int x = matrix.length-1; x >= 0; x--) {
            for (int y = 0; y < matrix.length; y++) {
                System.out.print(matrix[y][x] + " ");
            }
        }
         */

        //ausgabe
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++)
                System.out.print(newMatrix[i][j] + " ");
            System.out.println();
        }
        System.out.println();


    }
}
