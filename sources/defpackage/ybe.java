package defpackage;
public abstract class ybe {
    public static final rbe a;
    public static final rbe b;

    static {
        rbe rbeVar = null;
        try {
            rbeVar = (rbe) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = rbeVar;
        b = new Object();
    }
}
