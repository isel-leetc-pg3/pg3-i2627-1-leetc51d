package slides.streamsIO;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class MatrixRead3 {
    public static void main(String... args) {
        if (args.length > 0) {
            long start = System.currentTimeMillis();
            int row = -1, col = -1;

            try (DataInputStream in =
                         new DataInputStream(
                         new BufferedInputStream(
                         new FileInputStream(args[0])))) {
                row = in.readInt();
                col = in.readInt();
                double[][] data = new double[row][col];
                for (int i = 0; i < row; i++)
                    for (int j = 0; j < col; j++) {
                        data[i][j] = in.readDouble();
                        //System.out.println("data[" + i + "][" + j + "] = " + data[i][j]);
                    }
            }
            catch (IOException e) {
                System.out.println(e.getMessage());
            }

            long end = System.currentTimeMillis();
            System.out.println("MatrixRead3 [row:" + row + ", col: " + col + "]: " + (end-start) + " milliseconds.");
        }
        else System.out.println("Specify filename to read as application argument");
    }
}
