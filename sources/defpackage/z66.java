package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class z66 extends o8 {
    public final ViewGroup p;
    public final g76 q;

    public z66(g76 g76Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = g76Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        g76 g76Var = this.q;
        g76Var.w(viewGroup);
        Runnable runnable = g76Var.p;
        if (runnable != null) {
            runnable.run();
            g76Var.p = null;
        }
    }
}
