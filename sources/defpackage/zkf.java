package defpackage;
public abstract class zkf {
    public static final nkf a;
    public static final nkf b;

    static {
        nkf nkfVar = null;
        try {
            nkfVar = (nkf) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = nkfVar;
        b = new Object();
    }
}
