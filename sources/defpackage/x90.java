package defpackage;
public final class x90 implements s08 {
    public static final x90 a = new Object();
    public static final lf4 b = lf4.c("sessionId");
    public static final lf4 c = lf4.c("firstSessionId");
    public static final lf4 d = lf4.c("sessionIndex");
    public static final lf4 e = lf4.c("eventTimestampUs");
    public static final lf4 f = lf4.c("dataCollectionStatus");
    public static final lf4 g = lf4.c("firebaseInstallationId");
    public static final lf4 h = lf4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        aka akaVar = (aka) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, akaVar.a);
        t08Var.a(c, akaVar.b);
        t08Var.e(d, akaVar.c);
        t08Var.g(e, akaVar.d);
        t08Var.a(f, akaVar.e);
        t08Var.a(g, akaVar.f);
        t08Var.a(h, akaVar.g);
    }
}
