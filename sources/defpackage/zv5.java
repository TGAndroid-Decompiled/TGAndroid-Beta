package defpackage;
public final class zv5 extends bv5 {
    public final kv5 c;

    public zv5(kv5 kv5Var) {
        this.c = kv5Var;
    }

    @Override
    public final Object get(int i) {
        kv5 kv5Var = this.c;
        switch (kv5Var.d) {
            case 0:
                fz7 fz7Var = ((ri9) kv5Var.e).e;
                o7f.j(i, fz7Var.c);
                return new ez7(fz7Var, i);
            default:
                fz7 fz7Var2 = ((ri9) kv5Var.e).e;
                o7f.j(i, fz7Var2.c);
                return fz7Var2.a[i];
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
