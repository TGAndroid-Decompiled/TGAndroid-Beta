package defpackage;
public abstract class zug {
    public static final sug a;
    public static final sug b;

    static {
        sug sugVar = null;
        try {
            sugVar = (sug) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = sugVar;
        b = new Object();
    }
}
