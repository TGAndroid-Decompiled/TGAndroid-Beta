package defpackage;
public final class zj2 implements yra {
    public final xj2 a;
    public final bk2 b;

    public zj2(bk2 bk2Var, xj2 xj2Var) {
        this.b = bk2Var;
        this.a = xj2Var;
    }

    @Override
    public final void l(int i) {
        bk2 bk2Var = this.b;
        bk2Var.p1 = i;
        bk2Var.z0(true);
    }

    @Override
    public final void n() {
        int measuredHeight = this.b.j1.getMeasuredHeight();
        xj2 xj2Var = this.a;
        xj2Var.z(0 - xj2Var.getScrollX(), measuredHeight - xj2Var.getScrollY(), false);
    }
}
