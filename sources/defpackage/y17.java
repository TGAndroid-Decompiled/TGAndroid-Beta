package defpackage;
public final class y17 implements m27 {
    public final byte a;
    public final n27 b;
    public final long c;

    public y17(n27 n27Var, long j, byte b) {
        this.a = b;
        this.b = n27Var;
        this.c = j;
    }

    @Override
    public final void a(u07 u07Var) {
        byte b = this.a;
        long j = this.c;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                v17 v17Var = n27Var.j;
                v17Var.t();
                v17Var.t.W((int) j);
                return;
            default:
                v17 v17Var2 = n27Var.j;
                v17Var2.t();
                v17Var2.t.d(j);
                return;
        }
    }
}
