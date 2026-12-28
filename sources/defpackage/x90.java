package defpackage;
public final class x90 implements mz7 {
    public static final x90 a = new Object();
    public static final kf4 b = kf4.c("sessionId");
    public static final kf4 c = kf4.c("firstSessionId");
    public static final kf4 d = kf4.c("sessionIndex");
    public static final kf4 e = kf4.c("eventTimestampUs");
    public static final kf4 f = kf4.c("dataCollectionStatus");
    public static final kf4 g = kf4.c("firebaseInstallationId");
    public static final kf4 h = kf4.c("firebaseAuthenticationToken");

    @Override
    public final void a(Object obj, Object obj2) {
        gia giaVar = (gia) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, giaVar.a);
        nz7Var.a(c, giaVar.b);
        nz7Var.e(d, giaVar.c);
        nz7Var.g(e, giaVar.d);
        nz7Var.a(f, giaVar.e);
        nz7Var.a(g, giaVar.f);
        nz7Var.a(h, giaVar.g);
    }
}
