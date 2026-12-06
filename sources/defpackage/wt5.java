package defpackage;
public final class wt5 extends ys5 {
    public final ht5 c;

    public wt5(ht5 ht5Var) {
        this.c = ht5Var;
    }

    @Override
    public final Object get(int i) {
        ht5 ht5Var = this.c;
        switch (ht5Var.d) {
            case 0:
                kx7 kx7Var = ((og9) ht5Var.e).e;
                u4f.j(i, kx7Var.c);
                return new jx7(kx7Var, i);
            default:
                kx7 kx7Var2 = ((og9) ht5Var.e).e;
                u4f.j(i, kx7Var2.c);
                return kx7Var2.a[i];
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
