package defpackage;
public abstract class w6f {
    public static final a7f a;
    public static final a7f b;

    static {
        a7f a7fVar = null;
        try {
            a7fVar = (a7f) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = a7fVar;
        b = new Object();
    }
}
