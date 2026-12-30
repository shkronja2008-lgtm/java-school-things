import java.util.Scanner;

public class arrays2d {
    public static void main(String[] args) {
        Scanner lexo = new Scanner(System.in);
        int[][] notat = new int[3][3];

        for (int i = 0; i < notat.length; i++) {
            System.out.println("notat" + (i + 1) + ": ");
            for (int j = 0; j < notat[i].length; j++) {
                notat[i][j] = lexo.nextInt();
            }
        }

        for (int i = 0; i < notat.length; i++) {
            int sum = 0;
            for (int j = 0; j < notat[i].length; j++) {
                sum += notat[i][j];
            }
            double mesatarja = (double) sum / notat[i].length;
            System.out.println("Studenti" + (i + 1) + ": " + mesatarja);
        }

        lexo.close();
    }
}