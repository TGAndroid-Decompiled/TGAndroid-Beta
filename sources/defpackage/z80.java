package defpackage;
public final class z80 implements k68 {
    public static final z80 a = new Object();
    public static final hj4 b = hj4.c("type");
    public static final hj4 c = hj4.c("reason");
    public static final hj4 d = hj4.c("frames");
    public static final hj4 e = hj4.c("causedBy");
    public static final hj4 f = hj4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        i43 i43Var = (i43) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, ((sb0) i43Var).a);
        sb0 sb0Var = (sb0) i43Var;
        l68Var.a(c, sb0Var.b);
        l68Var.a(d, sb0Var.c);
        l68Var.a(e, sb0Var.d);
        l68Var.e(f, sb0Var.e);
    }
}
