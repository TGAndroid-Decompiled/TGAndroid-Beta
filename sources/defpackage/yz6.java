package defpackage;
public final class yz6 implements m07 {
    public final byte a;
    public final n07 b;
    public final long c;

    public yz6(n07 n07Var, long j, byte b) {
        this.a = b;
        this.b = n07Var;
        this.c = j;
    }

    @Override
    public final void a(uy6 uy6Var) {
        byte b = this.a;
        long j = this.c;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                vz6 vz6Var = n07Var.j;
                vz6Var.t();
                vz6Var.t.W((int) j);
                return;
            default:
                vz6 vz6Var2 = n07Var.j;
                vz6Var2.t();
                vz6Var2.t.g(j);
                return;
        }
    }
}
