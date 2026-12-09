package defpackage;
public final class w80 implements sy7 {
    public static final w80 a = new Object();
    public static final ce4 b = ce4.c("rolloutId");
    public static final ce4 c = ce4.c("parameterKey");
    public static final ce4 d = ce4.c("parameterValue");
    public static final ce4 e = ce4.c("variantId");
    public static final ce4 f = ce4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        wu9 wu9Var = (wu9) obj;
        ty7 ty7Var = (ty7) obj2;
        ty7Var.a(b, ((sb0) wu9Var).b);
        sb0 sb0Var = (sb0) wu9Var;
        ty7Var.a(c, sb0Var.c);
        ty7Var.a(d, sb0Var.d);
        ty7Var.a(e, sb0Var.e);
        ty7Var.g(f, sb0Var.f);
    }
}
