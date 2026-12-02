package defpackage;
public abstract class x6f {
    public static final b7f a;
    public static final b7f b;

    static {
        b7f b7fVar = null;
        try {
            b7fVar = (b7f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = b7fVar;
        b = new Object();
    }
}
