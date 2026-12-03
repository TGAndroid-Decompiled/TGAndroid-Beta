package defpackage;
public final class x17 implements l27 {
    public final byte a;
    public final m27 b;
    public final long c;

    public x17(m27 m27Var, long j, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = j;
    }

    @Override
    public final void a(t07 t07Var) {
        byte b = this.a;
        long j = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                u17 u17Var = m27Var.j;
                u17Var.t();
                u17Var.t.W((int) j);
                return;
            default:
                u17 u17Var2 = m27Var.j;
                u17Var2.t();
                u17Var2.t.d(j);
                return;
        }
    }
}
