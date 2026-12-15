package defpackage;
public abstract class wd6 {
    public static final vd6 a;
    public static final vd6 b;

    static {
        q59 q59Var = q59.c;
        vd6 vd6Var = null;
        try {
            vd6Var = (vd6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = vd6Var;
        b = new Object();
    }
}
