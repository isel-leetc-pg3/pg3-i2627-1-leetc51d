package slides.streamsIO;

import java.io.*;
import java.util.Locale;

public class MatrixWrite5 implements MatrixData {
    public static void main(String... args) {
//        double[][] data = new double[ROW][COL];
//        data[0][0] = Math.exp(2.0); data[0][1] = Math.exp(3.0); data[0][2] = Math.exp(4.0);
//        data[1][0] = Math.exp(-2.0); data[1][1] = Math.exp(-3.0); data[1][2] = Math.exp(-4.0);
        Locale.setDefault(Locale.US);
        if (args.length > 0) {

            int row = data.length;
            int col = data[0].length;
            for (int i = 0; i < row; i++)
                for (int j = 0; j < col; j++)
                    System.out.println("data[" + i + "][" + j + "] = " + data[i][j]);

//            long start = System.currentTimeMillis();

            try (PrintWriter out = new PrintWriter(new FileWriter(args[0]))) {
                out.println(row);
                out.println(col);
                for (int i = 0; i < row; i++)
                    for (int j = 0; j < col; j++)
                        out.println(data[i][j]);
            }
            catch(IOException e) {
                System.out.println(e.getMessage());
            }

//            long end = System.currentTimeMillis();
//            System.out.println("MatrixWrite4 [row:" + row + ", col: " + col + "]: " + (end-start) + " milliseconds.");
        }
        else System.out.println("Specify filename to write as application argument");
    }
}
