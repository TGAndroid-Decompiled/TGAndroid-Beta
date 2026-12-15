package defpackage;
public abstract class zd6 {
    public static final yd6 a;
    public static final yd6 b;

    static {
        u59 u59Var = u59.c;
        yd6 yd6Var = null;
        try {
            yd6Var = (yd6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yd6Var;
        b = new Object();
    }
}
