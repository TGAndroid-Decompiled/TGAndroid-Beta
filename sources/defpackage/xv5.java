package defpackage;
public final class xv5 extends zu5 {
    public final iv5 c;

    public xv5(iv5 iv5Var) {
        this.c = iv5Var;
    }

    @Override
    public final Object get(int i) {
        iv5 iv5Var = this.c;
        switch (iv5Var.d) {
            case 0:
                dz7 dz7Var = ((pi9) iv5Var.e).e;
                m7f.j(i, dz7Var.c);
                return new cz7(dz7Var, i);
            default:
                dz7 dz7Var2 = ((pi9) iv5Var.e).e;
                m7f.j(i, dz7Var2.c);
                return dz7Var2.a[i];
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
