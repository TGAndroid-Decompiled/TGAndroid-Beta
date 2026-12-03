package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class xx5 extends m8 {
    public final ViewGroup o;
    public final dy5 p;

    public xx5(dy5 dy5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = dy5Var;
        this.o = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        dy5 dy5Var = this.p;
        dy5Var.w(viewGroup);
        Runnable runnable = dy5Var.p;
        if (runnable != null) {
            runnable.run();
            dy5Var.p = null;
        }
    }
}
