package defpackage;
public abstract class wie {
    public static final pie a;
    public static final pie b;

    static {
        pie pieVar = null;
        try {
            pieVar = (pie) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = pieVar;
        b = new Object();
    }
}
