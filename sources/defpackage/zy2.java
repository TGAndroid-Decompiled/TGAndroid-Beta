package defpackage;

import android.view.ViewGroup;
public final class zy2 extends o8 {
    public final ez2 p;

    public zy2(ez2 ez2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = ez2Var;
    }

    @Override
    public final void dismiss() {
        d(true);
        iz2 iz2Var = this.p.a;
        iz2Var.k = null;
        iz2Var.K = false;
        if (iz2Var.R) {
            iz2Var.b();
        }
    }
}
