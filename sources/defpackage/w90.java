package defpackage;
public final class w90 implements mz7 {
    public static final w90 a = new Object();
    public static final kf4 b = kf4.c("eventType");
    public static final kf4 c = kf4.c("sessionData");
    public static final kf4 d = kf4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        aia aiaVar = (aia) obj;
        nz7 nz7Var = (nz7) obj2;
        aiaVar.getClass();
        nz7Var.a(b, p84.SESSION_START);
        nz7Var.a(c, aiaVar.a);
        nz7Var.a(d, aiaVar.b);
    }
}
