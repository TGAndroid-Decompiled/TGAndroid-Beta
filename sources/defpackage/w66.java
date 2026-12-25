package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class w66 extends o8 {
    public final ViewGroup p;
    public final d76 q;

    public w66(d76 d76Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = d76Var;
        this.p = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        d76 d76Var = this.q;
        d76Var.w(viewGroup);
        Runnable runnable = d76Var.p;
        if (runnable != null) {
            runnable.run();
            d76Var.p = null;
        }
    }
}
