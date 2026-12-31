package defpackage;
public final class x70 implements lw7 {
    public static final x70 a = new Object();
    public static final hd4 b = hd4.c("arch");
    public static final hd4 c = hd4.c("model");
    public static final hd4 d = hd4.c("cores");
    public static final hd4 e = hd4.c("ram");
    public static final hd4 f = hd4.c("diskSpace");
    public static final hd4 g = hd4.c("simulator");
    public static final hd4 h = hd4.c("state");
    public static final hd4 i = hd4.c("manufacturer");
    public static final hd4 j = hd4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        rz2 rz2Var = (rz2) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.e(b, ((oa0) rz2Var).a);
        oa0 oa0Var = (oa0) rz2Var;
        mw7Var.a(c, oa0Var.b);
        mw7Var.e(d, oa0Var.c);
        mw7Var.g(e, oa0Var.d);
        mw7Var.g(f, oa0Var.e);
        mw7Var.d(g, oa0Var.f);
        mw7Var.e(h, oa0Var.g);
        mw7Var.a(i, oa0Var.h);
        mw7Var.a(j, oa0Var.i);
    }
}
