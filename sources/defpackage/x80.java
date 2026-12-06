package defpackage;
public final class x80 implements nx7 {
    public static final x80 a = new Object();
    public static final yd4 b = yd4.c("eventType");
    public static final yd4 c = yd4.c("sessionData");
    public static final yd4 d = yd4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        zga zgaVar = (zga) obj;
        ox7 ox7Var = (ox7) obj2;
        zgaVar.getClass();
        ox7Var.a(b, o74.SESSION_START);
        ox7Var.a(c, zgaVar.a);
        ox7Var.a(d, zgaVar.b);
    }
}
