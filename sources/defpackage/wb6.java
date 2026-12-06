package defpackage;
public abstract class wb6 {
    public static final vb6 a;
    public static final vb6 b;

    static {
        o39 o39Var = o39.c;
        vb6 vb6Var = null;
        try {
            vb6Var = (vb6) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = vb6Var;
        b = new Object();
    }
}
