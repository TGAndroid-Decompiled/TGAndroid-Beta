package defpackage;

import android.view.View;
public final class xk6 implements Runnable {
    public final hl6 a;

    public xk6(hl6 hl6Var) {
        this.a = hl6Var;
    }

    @Override
    public final void run() {
        hl6 hl6Var = this.a;
        if (hl6Var.b == null) {
            return;
        }
        for (int i = 0; i < hl6Var.b.getChildCount(); i++) {
            View childAt = hl6Var.b.getChildAt(i);
            if (childAt instanceof el6) {
                el6 el6Var = (el6) childAt;
                if (el6Var.J) {
                    el6Var.b(el6Var.n, el6Var.r);
                }
            }
        }
        gl.e3(this, 500L);
    }
}
