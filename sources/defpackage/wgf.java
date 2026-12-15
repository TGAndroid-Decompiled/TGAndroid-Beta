package defpackage;
public abstract class wgf {
    public static void a(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 != null) {
                return;
            }
            bbd.f(jo4.x("null value in entry: ", obj.toString(), "=null"));
            return;
        }
        bbd.f("null key in entry: null=".concat(String.valueOf(obj2)));
    }
}
