package slides.streamsIO;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializableWriteDemo2 {
    public static void main(String... args) {
        if (args.length > 0 ) {
            SerializableClass2.SerializableClass22 class22 = new SerializableClass2.SerializableClass22("SClass22", 500, 5);
            SerializableClass2 class2 = new SerializableClass2("SClass2", 1000, 20, class22);

            System.out.println("class2: " + class2);
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(args[0]))) {
                out.writeObject(class2);
            }
            catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        else System.out.println("Specify file to output data as arg[0]");
    }
}
