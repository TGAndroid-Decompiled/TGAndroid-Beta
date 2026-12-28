package defpackage;
public final class yg9 {
    public static String a(ux4 ux4Var) {
        String obj = ux4Var.getClass().getGenericInterfaces()[0].toString();
        if (obj.startsWith("kotlin.jvm.functions.")) {
            return obj.substring(21);
        }
        return obj;
    }
}
