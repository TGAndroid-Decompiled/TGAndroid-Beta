package defpackage;
public abstract class y5f {
    public static final c6f a;
    public static final c6f b;

    static {
        c6f c6fVar = null;
        try {
            c6fVar = (c6f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = c6fVar;
        b = new Object();
    }
}
