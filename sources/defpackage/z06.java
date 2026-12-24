package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class z06 extends o8 {
    public final ViewGroup p;
    public final g16 q;

    public z06(g16 g16Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = g16Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        g16 g16Var = this.q;
        g16Var.w(viewGroup);
        Runnable runnable = g16Var.p;
        if (runnable != null) {
            runnable.run();
            g16Var.p = null;
        }
    }
}
