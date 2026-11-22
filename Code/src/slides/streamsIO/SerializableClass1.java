package slides.streamsIO;

import java.io.Serializable;

public class SerializableClass1 implements Serializable {
    public static class SerializableClass11 implements Serializable {
        private final String stringField;
        private final long longField;
        private final int intField;
        SerializableClass11(String s, long l, int i) {
            stringField = s; longField = l; intField = i;
        }
        public String toString() { return "stringField:\"" + stringField + "\", longField:" + longField + ", intField:" + intField; }
    }
    private final String stringField;
    private final long longField;
    private final int intField;
    private final SerializableClass11 class2Field;

    SerializableClass1(String s, long l, int i, SerializableClass11 c11) {
        stringField = s; longField = l; intField = i; class2Field = c11;
    }
    public String toString() { return "stringField:\"" + stringField + "\", longField:" + longField + ", intField:" + intField
            + ", class11Field:[" + class2Field + ']';
    }
}
