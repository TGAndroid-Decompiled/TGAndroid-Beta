package defpackage;
public final class x60 implements xv7 {
    public static final x60 a = new Object();
    public static final ld4 b = ld4.c("arch");
    public static final ld4 c = ld4.c("model");
    public static final ld4 d = ld4.c("cores");
    public static final ld4 e = ld4.c("ram");
    public static final ld4 f = ld4.c("diskSpace");
    public static final ld4 g = ld4.c("simulator");
    public static final ld4 h = ld4.c("state");
    public static final ld4 i = ld4.c("manufacturer");
    public static final ld4 j = ld4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.e(b, ((o90) g13Var).a);
        o90 o90Var = (o90) g13Var;
        yv7Var.a(c, o90Var.b);
        yv7Var.e(d, o90Var.c);
        yv7Var.g(e, o90Var.d);
        yv7Var.g(f, o90Var.e);
        yv7Var.d(g, o90Var.f);
        yv7Var.e(h, o90Var.g);
        yv7Var.a(i, o90Var.h);
        yv7Var.a(j, o90Var.i);
    }
}
