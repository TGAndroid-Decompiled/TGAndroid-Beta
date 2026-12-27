package defpackage;

import android.view.View;
public final class zw6 implements Runnable {
    public final jx6 a;

    public zw6(jx6 jx6Var) {
        this.a = jx6Var;
    }

    @Override
    public final void run() {
        jx6 jx6Var = this.a;
        if (jx6Var.b == null) {
            return;
        }
        for (int i = 0; i < jx6Var.b.getChildCount(); i++) {
            View childAt = jx6Var.b.getChildAt(i);
            if (childAt instanceof gx6) {
                gx6 gx6Var = (gx6) childAt;
                if (gx6Var.M) {
                    gx6Var.b(gx6Var.n, gx6Var.r);
                }
            }
        }
        an.i3(this, 500L);
    }
}
