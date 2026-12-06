package defpackage;
public abstract class y5e {
    public static final r5e a;
    public static final r5e b;

    static {
        r5e r5eVar = null;
        try {
            r5eVar = (r5e) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = r5eVar;
        b = new Object();
    }
}
