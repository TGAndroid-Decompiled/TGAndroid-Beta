package defpackage;
public abstract class y8i {
    public static final c9i a;
    public static final c9i b;

    static {
        c9i c9iVar = null;
        try {
            c9iVar = (c9i) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = c9iVar;
        b = new Object();
    }
}
