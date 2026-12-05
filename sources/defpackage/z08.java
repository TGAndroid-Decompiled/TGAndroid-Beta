package defpackage;

import android.view.ViewGroup;
public final class z08 extends sd9 {
    public a67 c;
    public Integer d;
    public tb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.b() == 0) {
            return false;
        }
        return this.c.D(ue9Var);
    }

    @Override
    public final int b() {
        a67 a67Var = this.c;
        int K = a67Var.K();
        a67Var.N0 = K;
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
    public final void t(ue9 ue9Var, int i) {
        if (i > 0) {
            this.c.t(ue9Var, i - 1);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            tb tbVar = new tb((byte) 23, viewGroup.getContext(), this);
            this.e = tbVar;
            return new ue9(tbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
