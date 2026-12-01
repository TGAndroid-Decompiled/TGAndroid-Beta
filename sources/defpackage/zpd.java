package defpackage;
public abstract class zpd {
    public static final qpd a = new Object();
    public static final qpd b;

    static {
        qpd qpdVar = null;
        try {
            qpdVar = (qpd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = qpdVar;
    }
}
