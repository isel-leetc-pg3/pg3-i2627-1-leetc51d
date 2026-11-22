package slides.streamsIO;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MatrixWrite3 implements MatrixData {

    public static void main(String... args) {
        double[][] data = new double[ROW][COL];
        data[0][0] = Math.exp(2.0); data[0][1] = Math.exp(3.0); data[0][2] = Math.exp(4.0);
        data[1][0] = Math.exp(-2.0); data[1][1] = Math.exp(-3.0); data[1][2] = Math.exp(-4.0);

        if (args.length > 0) {
            long start = System.currentTimeMillis();
            int row = -1, col = -1;

            try (DataOutputStream out =
                         new DataOutputStream(
                         new BufferedOutputStream(
                         new FileOutputStream(args[0])))) {
                //int row = data.length;
                //int col = data[0].length;
                row = data.length;
                col = data[0].length;
                out.writeInt(row);
                out.writeInt(col);
                for (int i = 0; i < row; i++)
                    for (int j = 0; j < col; j++) {
                        out.writeDouble(data[i][j]);
                        //System.out.println("data[" + i + "][" + j + "] = " + data[i][j]);
                    }
            }
            catch(IOException e) {
                System.out.println(e.getMessage());
            }

            long end = System.currentTimeMillis();
            System.out.println("MatrixWrite3 [row:" + row + ", col: " + col + "]: " + (end-start) + " milliseconds.");
        }
        else System.out.println("Specify filename to write as application argument");
    }
}
