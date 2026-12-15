package defpackage;
public abstract class z5e {
    public static final t5e a;
    public static final t5e b;

    static {
        t5e t5eVar = null;
        try {
            t5eVar = (t5e) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = t5eVar;
        b = new Object();
    }
}
