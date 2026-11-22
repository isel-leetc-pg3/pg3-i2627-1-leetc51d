package slides.streamsIO;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class MatrixWrite1 implements MatrixData {

    public static void main(String... args) {
        double[][] data = new double[ROW][COL];
        data[0][0] = Math.exp(2.0); data[0][1] = Math.exp(3.0); data[0][2] = Math.exp(4.0);
        data[1][0] = Math.exp(-2.0); data[1][1] = Math.exp(-3.0); data[1][2] = Math.exp(-4.0);

        if (args.length > 0) {
            long start = System.currentTimeMillis();
            int row = -1, col = -1;

            try (FileOutputStream out = new FileOutputStream(args[0])) {
                //int row = data.length;
                //int col = data[0].length;
                row = data.length;
                col = data[0].length;
                writeInt(row, out);
                writeInt(col, out);
                for (int i = 0; i < row; i++)
                    for (int j = 0; j < col; j++) {
                        writeDouble(data[i][j], out);
                        //System.out.println("data[" + i + "][" + j + "] = " + data[i][j]);
                    }
            }
            catch(IOException e) {
                System.out.println(e.getMessage());
            }

            long end = System.currentTimeMillis();
            System.out.println("MatrixWrite1 [row:" + row + ", col: " + col + "]: " + (end-start) + " milliseconds.");

        }
        else System.out.println("Specify filename to write as application argument");
    }
    public static void writeInt(int i, OutputStream out) throws IOException {
        byte[] buf = new byte[4];
        for (int k = 3; k >= 0; k--) {
            buf[k] = (byte)(i & 0xFF);
            i >>>= 8;
        }
        out.write(buf);
    }
    public static void writeDouble(double d, OutputStream out) throws IOException {
        byte[] buf = new byte[8];
        long l = Double.doubleToLongBits(d);
        for (int k = 7; k >= 0; k--) {
            buf[k] = (byte)(l & 0xFF);
            l >>>= 8;
        }
        out.write(buf);
    }
}
