package defpackage;
public abstract class vvh {
    public static final jvh a;
    public static final jvh b;

    static {
        jvh jvhVar = null;
        try {
            jvhVar = (jvh) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = jvhVar;
        b = new Object();
    }
}
