package defpackage;

import android.view.View;
public final class wl4 implements Runnable {
    public final byte a;
    public final yl4 b;

    public wl4(yl4 yl4Var, byte b) {
        this.a = b;
        this.b = yl4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl4 yl4Var = this.b;
        switch (b) {
            case 0:
                View view = yl4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    xl4 xl4Var = yl4Var.s;
                    xl4Var.getClass();
                    System.currentTimeMillis();
                    xl4Var.c = false;
                    yl4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = yl4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    xl4 xl4Var2 = yl4Var.s;
                    xl4Var2.b = false;
                    xl4Var2.a();
                    return;
                }
                return;
        }
    }
}
