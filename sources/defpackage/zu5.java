package defpackage;
public final class zu5 extends bu5 {
    public final ku5 c;

    public zu5(ku5 ku5Var) {
        this.c = ku5Var;
    }

    @Override
    public final Object get(int i) {
        ku5 ku5Var = this.c;
        switch (ku5Var.d) {
            case 0:
                cy7 cy7Var = ((jh9) ku5Var.e).e;
                g5f.j(i, cy7Var.c);
                return new by7(cy7Var, i);
            default:
                cy7 cy7Var2 = ((jh9) ku5Var.e).e;
                g5f.j(i, cy7Var2.c);
                return cy7Var2.a[i];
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
