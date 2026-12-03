package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class vx5 extends m8 {
    public final ViewGroup o;
    public final by5 p;

    public vx5(by5 by5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = by5Var;
        this.o = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        by5 by5Var = this.p;
        by5Var.w(viewGroup);
        Runnable runnable = by5Var.p;
        if (runnable != null) {
            runnable.run();
            by5Var.p = null;
        }
    }
}
