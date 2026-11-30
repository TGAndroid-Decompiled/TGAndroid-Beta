package defpackage;

import android.view.ViewGroup;
public final class xx7 extends qa9 {
    public x37 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.b() == 0) {
            return false;
        }
        return this.c.D(ub9Var);
    }

    @Override
    public final int b() {
        x37 x37Var = this.c;
        int K = x37Var.K();
        x37Var.N0 = K;
        return K + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return -983904;
        }
        return this.c.d(i - 1);
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        if (i > 0) {
            this.c.t(ub9Var, i - 1);
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            tb tbVar = new tb((byte) 23, viewGroup.getContext(), this);
            this.e = tbVar;
            return new ub9(tbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
