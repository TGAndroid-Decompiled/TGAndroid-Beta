package defpackage;
public final class z80 implements y68 {
    public static final z80 a = new Object();
    public static final jj4 b = jj4.c("type");
    public static final jj4 c = jj4.c("reason");
    public static final jj4 d = jj4.c("frames");
    public static final jj4 e = jj4.c("causedBy");
    public static final jj4 f = jj4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        k43 k43Var = (k43) obj;
        z68 z68Var = (z68) obj2;
        z68Var.a(b, ((sb0) k43Var).a);
        sb0 sb0Var = (sb0) k43Var;
        z68Var.a(c, sb0Var.b);
        z68Var.a(d, sb0Var.c);
        z68Var.a(e, sb0Var.d);
        z68Var.e(f, sb0Var.e);
    }
}
