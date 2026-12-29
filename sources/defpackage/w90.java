package defpackage;
public final class w90 implements s08 {
    public static final w90 a = new Object();
    public static final lf4 b = lf4.c("eventType");
    public static final lf4 c = lf4.c("sessionData");
    public static final lf4 d = lf4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        uja ujaVar = (uja) obj;
        t08 t08Var = (t08) obj2;
        ujaVar.getClass();
        t08Var.a(b, q84.SESSION_START);
        t08Var.a(c, ujaVar.a);
        t08Var.a(d, ujaVar.b);
    }
}
