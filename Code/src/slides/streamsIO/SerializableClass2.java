package slides.streamsIO;

import java.io.IOException;
import java.io.Serializable;

public class SerializableClass2 implements Serializable {
    public static class SerializableClass22 implements Serializable {
        private final String stringField;
        private final long longField;
        private final int intField;
        SerializableClass22(String s, long l, int i) {
            stringField = s; longField = l; intField = i;
        }
        public String toString() { return "stringField:\"" + stringField + "\", longField:" + longField + ", intField:" + intField; }
        /*
        Specialize writeObject: well, do the same as writing all fields or, better yet, not defining writeObject.
         */
        private void writeObject(java.io.ObjectOutputStream out) throws IOException {
            out.defaultWriteObject(); // same as: out.writeUTF(stringField); out.writeLong(lognField); out.writeInt(intField);
        }
        /*
        Specialize readObject: well, do the same as reading all fields or, better yet, not defining readObject.
         */
        private void readObject(java.io.ObjectInputStream in) throws IOException, ClassNotFoundException {
            in.defaultReadObject(); // same as: stringField = (String)in.readUTF(); longField = (long)in.readLong(); intField = (int)in.readInt();
        }
    }
    private String stringField;
    private final long longField;
    private final int intField;
    private SerializableClass22 class22Field;

    SerializableClass2(String s, long l, int i, SerializableClass22 c22) {
        stringField = s; longField = l; intField = i; class22Field = c22;
    }
    public String toString() { return "stringField:\"" + stringField + "\", longField:" + longField + ", intField:" + intField
            + ", class22Field:[" + class22Field + ']';
    }
    /*
    Specialize writeObject: write only fields stringField and class22Field; does not write longField and intField.
     */
    private void writeObject(java.io.ObjectOutputStream out) throws IOException {
        out.writeUTF(stringField);
        out.writeObject(class22Field);
    }
    /*
    Specialize readObject: read only fields stringField and class22Field; does not read longField and intField.
     */
    private void readObject(java.io.ObjectInputStream in) throws IOException, ClassNotFoundException {
        stringField = (String)in.readUTF();
        class22Field = (SerializableClass22) in.readObject();
    }
}
