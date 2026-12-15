package defpackage;
public final class x80 implements cz7 {
    public static final x80 a = new Object();
    public static final pe4 b = pe4.c("rolloutId");
    public static final pe4 c = pe4.c("parameterKey");
    public static final pe4 d = pe4.c("parameterValue");
    public static final pe4 e = pe4.c("variantId");
    public static final pe4 f = pe4.c("templateVersion");

    @Override
    public final void a(Object obj, Object obj2) {
        uv9 uv9Var = (uv9) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.a(b, ((tb0) uv9Var).b);
        tb0 tb0Var = (tb0) uv9Var;
        dz7Var.a(c, tb0Var.c);
        dz7Var.a(d, tb0Var.d);
        dz7Var.a(e, tb0Var.e);
        dz7Var.g(f, tb0Var.f);
    }
}
