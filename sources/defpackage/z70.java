package defpackage;
public final class z70 implements j58 {
    public static final z70 a = new Object();
    public static final fi4 b = fi4.c("type");
    public static final fi4 c = fi4.c("reason");
    public static final fi4 d = fi4.c("frames");
    public static final fi4 e = fi4.c("causedBy");
    public static final fi4 f = fi4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        h33 h33Var = (h33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, ((sa0) h33Var).a);
        sa0 sa0Var = (sa0) h33Var;
        k58Var.a(c, sa0Var.b);
        k58Var.a(d, sa0Var.c);
        k58Var.a(e, sa0Var.d);
        k58Var.e(f, sa0Var.e);
    }
}
