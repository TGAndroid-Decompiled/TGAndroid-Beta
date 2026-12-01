package defpackage;

import android.view.View;
public final class ym6 implements Runnable {
    public final in6 a;

    public ym6(in6 in6Var) {
        this.a = in6Var;
    }

    @Override
    public final void run() {
        in6 in6Var = this.a;
        if (in6Var.b == null) {
            return;
        }
        for (int i = 0; i < in6Var.b.getChildCount(); i++) {
            View childAt = in6Var.b.getChildAt(i);
            if (childAt instanceof fn6) {
                fn6 fn6Var = (fn6) childAt;
                if (fn6Var.J) {
                    fn6Var.b(fn6Var.n, fn6Var.r);
                }
            }
        }
        gl.e3(this, 500L);
    }
}
