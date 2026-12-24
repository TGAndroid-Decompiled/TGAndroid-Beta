package defpackage;
public abstract class yyd {
    public static final oyd a = new Object();
    public static final oyd b;

    static {
        oyd oydVar = null;
        try {
            oydVar = (oyd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = oydVar;
    }
}
