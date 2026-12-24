package defpackage;

import android.view.ViewGroup;
public final class x48 extends ai9 {
    public b97 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.b() == 0) {
            return false;
        }
        return this.c.D(cj9Var);
    }

    @Override
    public final int b() {
        b97 b97Var = this.c;
        int K = b97Var.K();
        b97Var.N0 = K;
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
    public final void t(cj9 cj9Var, int i) {
        if (i > 0) {
            this.c.t(cj9Var, i - 1);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new cj9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
