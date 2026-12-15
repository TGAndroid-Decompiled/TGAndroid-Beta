package defpackage;
public abstract class x0f {
    public static final o0f a = new Object();
    public static final o0f b;

    static {
        o0f o0fVar = null;
        try {
            o0fVar = (o0f) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = o0fVar;
    }
}
