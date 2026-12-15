package defpackage;
public abstract class yd6 {
    public static final xd6 a;
    public static final xd6 b;

    static {
        t59 t59Var = t59.c;
        xd6 xd6Var = null;
        try {
            xd6Var = (xd6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = xd6Var;
        b = new Object();
    }
}
