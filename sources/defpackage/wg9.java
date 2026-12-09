package defpackage;
public final class wg9 {
    public static String a(dw4 dw4Var) {
        String obj = dw4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
