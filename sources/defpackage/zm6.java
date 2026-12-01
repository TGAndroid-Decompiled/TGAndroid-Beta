package defpackage;

import android.view.View;
public final class zm6 implements Runnable {
    public final jn6 a;

    public zm6(jn6 jn6Var) {
        this.a = jn6Var;
    }

    @Override
    public final void run() {
        jn6 jn6Var = this.a;
        if (jn6Var.b == null) {
            return;
        }
        for (int i = 0; i < jn6Var.b.getChildCount(); i++) {
            View childAt = jn6Var.b.getChildAt(i);
            if (childAt instanceof gn6) {
                gn6 gn6Var = (gn6) childAt;
                if (gn6Var.J) {
                    gn6Var.b(gn6Var.n, gn6Var.r);
                }
            }
        }
        gl.e3(this, 500L);
    }
}
