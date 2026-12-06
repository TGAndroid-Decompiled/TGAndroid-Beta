package defpackage;
public abstract class w6f {
    public static final k6f a;
    public static final k6f b;

    static {
        k6f k6fVar = null;
        try {
            k6fVar = (k6f) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = k6fVar;
        b = new Object();
    }
}
