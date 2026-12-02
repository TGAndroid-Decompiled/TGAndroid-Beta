package defpackage;
public abstract class wp7 {
    public static final vp7 a;
    public static final vp7 b;

    static {
        y19 y19Var = y19.c;
        vp7 vp7Var = null;
        try {
            vp7Var = (vp7) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = vp7Var;
        b = new Object();
    }
}
