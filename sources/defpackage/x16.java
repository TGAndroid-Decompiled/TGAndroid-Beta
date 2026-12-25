package defpackage;
public final class x16 extends x06 {
    public final g16 c;

    public x16(g16 g16Var) {
        this.c = g16Var;
    }

    @Override
    public final Object get(int i) {
        g16 g16Var = this.c;
        switch (g16Var.d) {
            case 0:
                h68 h68Var = ((fq9) g16Var.e).e;
                tjf.j(i, h68Var.c);
                return new g68(h68Var, i);
            default:
                h68 h68Var2 = ((fq9) g16Var.e).e;
                tjf.j(i, h68Var2.c);
                return h68Var2.a[i];
        }
    }

    @Override
    public final boolean m() {
        return this.c.m();
    }

    @Override
    public final int size() {
        return this.c.size();
    }
}
