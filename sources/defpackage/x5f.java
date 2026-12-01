package defpackage;
public abstract class x5f {
    public static final b6f a;
    public static final b6f b;

    static {
        b6f b6fVar = null;
        try {
            b6fVar = (b6f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = b6fVar;
        b = new Object();
    }
}
