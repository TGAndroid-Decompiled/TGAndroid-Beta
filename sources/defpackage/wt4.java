package defpackage;

import android.view.View;
public final class wt4 implements Runnable {
    public final byte a;
    public final yt4 b;

    public wt4(yt4 yt4Var, byte b) {
        this.a = b;
        this.b = yt4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yt4 yt4Var = this.b;
        switch (b) {
            case 0:
                View view = yt4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    xt4 xt4Var = yt4Var.s;
                    xt4Var.getClass();
                    System.currentTimeMillis();
                    xt4Var.c = false;
                    yt4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = yt4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    xt4 xt4Var2 = yt4Var.s;
                    xt4Var2.b = false;
                    xt4Var2.a();
                    return;
                }
                return;
        }
    }
}
