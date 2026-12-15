package defpackage;
public final class wv5 extends yu5 {
    public final hv5 c;

    public wv5(hv5 hv5Var) {
        this.c = hv5Var;
    }

    @Override
    public final Object get(int i) {
        hv5 hv5Var = this.c;
        switch (hv5Var.d) {
            case 0:
                cz7 cz7Var = ((oi9) hv5Var.e).e;
                k7f.j(i, cz7Var.c);
                return new bz7(cz7Var, i);
            default:
                cz7 cz7Var2 = ((oi9) hv5Var.e).e;
                k7f.j(i, cz7Var2.c);
                return cz7Var2.a[i];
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
