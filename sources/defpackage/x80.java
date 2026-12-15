package defpackage;
public final class x80 implements iz7 {
    public static final x80 a = new Object();
    public static final se4 b = se4.c("rolloutId");
    public static final se4 c = se4.c("parameterKey");
    public static final se4 d = se4.c("parameterValue");
    public static final se4 e = se4.c("variantId");
    public static final se4 f = se4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        aw9 aw9Var = (aw9) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.a(b, ((tb0) aw9Var).b);
        tb0 tb0Var = (tb0) aw9Var;
        jz7Var.a(c, tb0Var.c);
        jz7Var.a(d, tb0Var.d);
        jz7Var.a(e, tb0Var.e);
        jz7Var.g(f, tb0Var.f);
    }
}
