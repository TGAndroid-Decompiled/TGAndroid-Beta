package defpackage;
public abstract class xcf {
    public static final lcf a;
    public static final lcf b;

    static {
        lcf lcfVar = null;
        try {
            lcfVar = (lcf) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = lcfVar;
        b = new Object();
    }
}
