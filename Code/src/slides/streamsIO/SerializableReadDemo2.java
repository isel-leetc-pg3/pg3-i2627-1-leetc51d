package slides.streamsIO;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class SerializableReadDemo2 {
    public static void main(String... args) {
        if (args.length > 0 ) {
            SerializableClass2 class2 = null;

            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(args[0]))) {
                class2 = (SerializableClass2)in.readObject();
                System.out.println("class2: " + class2);
            }
            catch (IOException | ClassNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
        else System.out.println("Specify file to output data as arg[0]");
    }
}
