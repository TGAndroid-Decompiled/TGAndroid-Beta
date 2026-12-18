package defpackage;
public final class z97 implements ma7 {
    public final byte a;
    public final na7 b;
    public final long c;

    public z97(na7 na7Var, long j, byte b) {
        this.a = b;
        this.b = na7Var;
        this.c = j;
    }

    @Override
    public final void a(v87 v87Var) {
        byte b = this.a;
        long j = this.c;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                w97 w97Var = na7Var.j;
                w97Var.t();
                w97Var.t.W((int) j);
                return;
            default:
                w97 w97Var2 = na7Var.j;
                w97Var2.t();
                w97Var2.t.c(j);
                return;
        }
    }
}
