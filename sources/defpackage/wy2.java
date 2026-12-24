package defpackage;

import android.view.ViewGroup;
public final class wy2 extends o8 {
    public final bz2 p;

    public wy2(bz2 bz2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = bz2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        fz2 fz2Var = this.p.a;
        fz2Var.k = null;
        fz2Var.K = false;
        if (fz2Var.R) {
            fz2Var.b();
        }
    }
}
