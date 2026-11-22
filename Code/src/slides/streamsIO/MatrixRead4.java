package slides.streamsIO;

import java.io.*;

public class MatrixRead4 {
    public static void main(String... args) {
        if (args.length > 0) {
            long start = System.currentTimeMillis();
            int row = -1, col = -1;

            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(args[0]))) {
                double[][] data = (double[][])in.readObject();
//                int row = data.length;
//                int col = data[0].length;
                row = data.length;
                col = data[0].length;
//                for (int i = 0; i < row; i++)
//                    for (int j = 0; j < col; j++)
//                        System.out.println("data[" + i + "][" + j + "] = " + data[i][j]);
            }
            catch (IOException | ClassNotFoundException e) {
                System.out.println(e.getMessage());
            }

            long end = System.currentTimeMillis();
            System.out.println("MatrixRead4 [row:" + row + ", col: " + col + "]: " + (end-start) + " milliseconds.");
        }
        else System.out.println("Specify filename to read as application argument");
    }
}
