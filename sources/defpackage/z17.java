package defpackage;
public final class z17 implements n27 {
    public final byte a;
    public final o27 b;
    public final long c;

    public z17(o27 o27Var, long j, byte b) {
        this.a = b;
        this.b = o27Var;
        this.c = j;
    }

    @Override
    public final void a(u07 u07Var) {
        byte b = this.a;
        long j = this.c;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                w17 w17Var = o27Var.j;
                w17Var.t();
                w17Var.t.W((int) j);
                return;
            default:
                w17 w17Var2 = o27Var.j;
                w17Var2.t();
                w17Var2.t.d(j);
                return;
        }
    }
}
