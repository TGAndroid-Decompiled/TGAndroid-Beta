package defpackage;
public abstract class wa4 {
    public static final va4 a = new Object();
    public static final va4 b;

    static {
        u59 u59Var = u59.c;
        va4 va4Var = null;
        try {
            va4Var = (va4) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = va4Var;
    }
}
