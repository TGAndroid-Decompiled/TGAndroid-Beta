package defpackage;
public final class x80 implements fz7 {
    public static final x80 a = new Object();
    public static final re4 b = re4.c("rolloutId");
    public static final re4 c = re4.c("parameterKey");
    public static final re4 d = re4.c("parameterValue");
    public static final re4 e = re4.c("variantId");
    public static final re4 f = re4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        xv9 xv9Var = (xv9) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.a(b, ((tb0) xv9Var).b);
        tb0 tb0Var = (tb0) xv9Var;
        gz7Var.a(c, tb0Var.c);
        gz7Var.a(d, tb0Var.d);
        gz7Var.a(e, tb0Var.e);
        gz7Var.g(f, tb0Var.f);
    }
}
