package defpackage;

import android.view.ViewGroup;
public final class w98 extends an9 {
    public pd7 c;
    public Integer d;
    public wb e;
    public boolean f;
    public int h;

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.b() == 0) {
            return false;
        }
        return this.c.D(co9Var);
    }

    @Override
    public final int b() {
        pd7 pd7Var = this.c;
        int K = pd7Var.K();
        pd7Var.Q0 = K;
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
    public final void t(co9 co9Var, int i) {
        if (i > 0) {
            this.c.t(co9Var, i - 1);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        if (i == -983904) {
            wb wbVar = new wb((byte) 23, viewGroup.getContext(), this);
            this.e = wbVar;
            return new co9(wbVar);
        }
        return this.c.x(viewGroup, i);
    }
}
