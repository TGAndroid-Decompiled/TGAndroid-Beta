package defpackage;
public abstract class wcf {
    public static final kcf a;
    public static final kcf b;

    static {
        kcf kcfVar = null;
        try {
            kcfVar = (kcf) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = kcfVar;
        b = new Object();
    }
}
