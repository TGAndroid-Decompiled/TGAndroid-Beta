package defpackage;
public final class z60 implements sy7 {
    public static final z60 a = new Object();
    public static final ce4 b = ce4.c("pid");
    public static final ce4 c = ce4.c("processName");
    public static final ce4 d = ce4.c("reasonCode");
    public static final ce4 e = ce4.c("importance");
    public static final ce4 f = ce4.c("pss");
    public static final ce4 g = ce4.c("rss");
    public static final ce4 h = ce4.c("timestamp");
    public static final ce4 i = ce4.c("traceFile");
    public static final ce4 j = ce4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.e(b, ((n90) i13Var).a);
        n90 n90Var = (n90) i13Var;
        ty7Var.a(c, n90Var.b);
        ty7Var.e(d, n90Var.c);
        ty7Var.e(e, n90Var.d);
        ty7Var.g(f, n90Var.e);
        ty7Var.g(g, n90Var.f);
        ty7Var.g(h, n90Var.g);
        ty7Var.a(i, n90Var.h);
        ty7Var.a(j, n90Var.i);
    }
}
