package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class wx5 extends m8 {
    public final ViewGroup o;
    public final cy5 p;

    public wx5(cy5 cy5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = cy5Var;
        this.o = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        cy5 cy5Var = this.p;
        cy5Var.w(viewGroup);
        Runnable runnable = cy5Var.p;
        if (runnable != null) {
            runnable.run();
            cy5Var.p = null;
        }
    }
}
