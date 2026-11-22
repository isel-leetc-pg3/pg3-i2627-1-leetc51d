package slides.streamsIO;

import java.io.*;

public class SerializableReadDemo1 {
    public static void main(String... args) {
        if (args.length > 0 ) {
            SerializableClass1 class1 = null;

            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(args[0]))) {
                class1 = (SerializableClass1)in.readObject();
                System.out.println("class1: " + class1);
            }
            catch (IOException | ClassNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
        else System.out.println("Specify file to output data as arg[0]");
    }
}
