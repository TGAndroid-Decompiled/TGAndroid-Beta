package defpackage;
public abstract class zwg {
    public static final qwg a = new Object();
    public static final qwg b;

    static {
        qwg qwgVar = null;
        try {
            qwgVar = (qwg) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = qwgVar;
    }
}
