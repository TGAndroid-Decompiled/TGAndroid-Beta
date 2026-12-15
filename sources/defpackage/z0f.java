package defpackage;
public abstract class z0f {
    public static final q0f a = new Object();
    public static final q0f b;

    static {
        q0f q0fVar = null;
        try {
            q0fVar = (q0f) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = q0fVar;
    }
}
