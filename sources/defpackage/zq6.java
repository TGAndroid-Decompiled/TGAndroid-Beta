package defpackage;
public abstract class zq6 {
    public static final yq6 a;
    public static final yq6 b;

    static {
        q59 q59Var = q59.c;
        yq6 yq6Var = null;
        try {
            yq6Var = (yq6) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = yq6Var;
        b = new Object();
    }
}
