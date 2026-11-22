package slides.streamsIO;

import java.io.*;

public class SerializableWriteDemo1 {
    public static void main(String... args) {
        if (args.length > 0 ) {
            SerializableClass1.SerializableClass11 class11 = new SerializableClass1.SerializableClass11("SClass11", 500, 5);
            SerializableClass1 class1 = new SerializableClass1("SClass1", 1000, 20, class11);

            System.out.println("class1: " + class1);
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(args[0]))) {
                out.writeObject(class1);
            }
            catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        else System.out.println("Specify file to output data as arg[0]");
    }
}
