package defpackage;

import android.view.ViewGroup;
public final class x08 extends qb9 {
    public d57 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.b() == 0) {
            return false;
        }
        return this.c.D(rc9Var);
    }

    @Override
    public final int b() {
        d57 d57Var = this.c;
        int K = d57Var.K();
        d57Var.Q0 = K;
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
    public final void t(rc9 rc9Var, int i) {
        if (i > 0) {
            this.c.t(rc9Var, i - 1);
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 25, viewGroup.getContext(), this);
            this.e = wbVar;
            return new rc9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
