package defpackage;
public final class y60 implements gx7 {
    public static final y60 a = new Object();
    public static final ud4 b = ud4.c("arch");
    public static final ud4 c = ud4.c("model");
    public static final ud4 d = ud4.c("cores");
    public static final ud4 e = ud4.c("ram");
    public static final ud4 f = ud4.c("diskSpace");
    public static final ud4 g = ud4.c("simulator");
    public static final ud4 h = ud4.c("state");
    public static final ud4 i = ud4.c("manufacturer");
    public static final ud4 j = ud4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.e(b, ((p90) g13Var).a);
        p90 p90Var = (p90) g13Var;
        hx7Var.a(c, p90Var.b);
        hx7Var.e(d, p90Var.c);
        hx7Var.g(e, p90Var.d);
        hx7Var.g(f, p90Var.e);
        hx7Var.d(g, p90Var.f);
        hx7Var.e(h, p90Var.g);
        hx7Var.a(i, p90Var.h);
        hx7Var.a(j, p90Var.i);
    }
}
