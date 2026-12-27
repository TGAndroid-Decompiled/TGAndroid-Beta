package defpackage;
public final class x80 implements t68 {
    public static final x80 a = new Object();
    public static final cj4 b = cj4.c("type");
    public static final cj4 c = cj4.c("reason");
    public static final cj4 d = cj4.c("frames");
    public static final cj4 e = cj4.c("causedBy");
    public static final cj4 f = cj4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        c43 c43Var = (c43) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, ((qb0) c43Var).a);
        qb0 qb0Var = (qb0) c43Var;
        u68Var.a(c, qb0Var.b);
        u68Var.a(d, qb0Var.c);
        u68Var.a(e, qb0Var.d);
        u68Var.e(f, qb0Var.e);
    }
}
