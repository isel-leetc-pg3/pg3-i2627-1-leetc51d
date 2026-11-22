package slides.streamsIO;

import java.io.*;
import java.util.Locale;
import java.util.Scanner;

public class MatrixRead5 {
    public static void main(String... args) {
        Locale.setDefault(Locale.US);
        if (args.length > 0) {
//            long start = System.currentTimeMillis();
//            int row = -1, col = -1;

//            try (BufferedReader in = new BufferedReader(new FileReader(args[0]))) {
//
//                int row = Integer.parseInt(in.readLine());
//                int col = Integer.parseInt(in.readLine());
//                double[][] data = new double[row][col];
////                row = data.length;
////                col = data[0].length;
//                for (int i = 0; i < row; i++)
//                    for (int j = 0; j < col; j++) {
//                        data[i][j] = Double.parseDouble(in.readLine());
//                        System.out.println("data[" + i + "][" + j + "] = " + data[i][j]);
//                    }
//            }
            try (Scanner in = new Scanner(new FileReader(args[0]))) {

                int row = in.nextInt();
                int col = in.nextInt();
                double[][] data = new double[row][col];
//                row = data.length;
//                col = data[0].length;
                for (int i = 0; i < row; i++)
                    for (int j = 0; j < col; j++) {
                        data[i][j] = in.nextDouble();
                        System.out.println("data[" + i + "][" + j + "] = " + data[i][j]);
                    }
            }
            catch (IOException e) {
                System.out.println(e.getMessage());
            }

//            long end = System.currentTimeMillis();
//            System.out.println("MatrixRead4 [row:" + row + ", col: " + col + "]: " + (end-start) + " milliseconds.");
        }
        else System.out.println("Specify filename to read as application argument");
    }
}
