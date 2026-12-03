package defpackage;
public abstract class z94 {
    public static final y94 a = new Object();
    public static final y94 b;

    static {
        y19 y19Var = y19.c;
        y94 y94Var = null;
        try {
            y94Var = (y94) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = y94Var;
    }
}
