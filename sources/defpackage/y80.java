package defpackage;
public final class y80 implements nx7 {
    public static final y80 a = new Object();
    public static final yd4 b = yd4.c("sessionId");
    public static final yd4 c = yd4.c("firstSessionId");
    public static final yd4 d = yd4.c("sessionIndex");
    public static final yd4 e = yd4.c("eventTimestampUs");
    public static final yd4 f = yd4.c("dataCollectionStatus");
    public static final yd4 g = yd4.c("firebaseInstallationId");
    public static final yd4 h = yd4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        fha fhaVar = (fha) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, fhaVar.a);
        ox7Var.a(c, fhaVar.b);
        ox7Var.e(d, fhaVar.c);
        ox7Var.g(e, fhaVar.d);
        ox7Var.a(f, fhaVar.e);
        ox7Var.a(g, fhaVar.f);
        ox7Var.a(h, fhaVar.g);
    }
}
