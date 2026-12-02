package defpackage;
public abstract class xpf {
    public static final wpf a = new Object();
    public static final wpf b;

    static {
        wpf wpfVar = null;
        try {
            wpfVar = (wpf) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = wpfVar;
    }
}
