package defpackage;
public abstract class wpf {
    public static final vpf a = new Object();
    public static final vpf b;

    static {
        vpf vpfVar = null;
        try {
            vpfVar = (vpf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = vpfVar;
    }
}
