package defpackage;

import android.view.ViewGroup;
public final class y03 extends o8 {
    public final d13 p;

    public y03(d13 d13Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = d13Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        h13 h13Var = this.p.a;
        h13Var.k = null;
        h13Var.K = false;
        if (h13Var.R) {
            h13Var.b();
        }
    }
}
