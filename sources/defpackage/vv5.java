package defpackage;

import android.view.View;
import android.view.ViewGroup;
public final class vv5 extends m8 {
    public final ViewGroup o;
    public final bw5 p;

    public vv5(bw5 bw5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = bw5Var;
        this.o = viewGroup;
    }

    @Override
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        bw5 bw5Var = this.p;
        bw5Var.v(viewGroup);
        Runnable runnable = bw5Var.p;
        if (runnable != null) {
            runnable.run();
            bw5Var.p = null;
        }
    }
}
