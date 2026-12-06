package defpackage;
public abstract class xsd {
    public static final osd a = new Object();
    public static final osd b;

    static {
        osd osdVar = null;
        try {
            osdVar = (osd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = osdVar;
    }
}
