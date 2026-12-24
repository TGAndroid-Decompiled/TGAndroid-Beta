package defpackage;
public final class x80 implements m08 {
    public static final x80 a = new Object();
    public static final pe4 b = pe4.c("rolloutId");
    public static final pe4 c = pe4.c("parameterKey");
    public static final pe4 d = pe4.c("parameterValue");
    public static final pe4 e = pe4.c("variantId");
    public static final pe4 f = pe4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        ux9 ux9Var = (ux9) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((tb0) ux9Var).b);
        tb0 tb0Var = (tb0) ux9Var;
        n08Var.a(c, tb0Var.c);
        n08Var.a(d, tb0Var.d);
        n08Var.a(e, tb0Var.e);
        n08Var.g(f, tb0Var.f);
    }
}
