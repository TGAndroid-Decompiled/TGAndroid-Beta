package defpackage;
public abstract class zhg {
    public static final phg a = new Object();
    public static final phg b;

    static {
        phg phgVar = null;
        try {
            phgVar = (phg) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = phgVar;
    }
}
