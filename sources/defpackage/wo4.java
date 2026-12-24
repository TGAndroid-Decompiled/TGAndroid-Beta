package defpackage;

import android.view.View;
public final class wo4 implements Runnable {
    public final byte a;
    public final yo4 b;

    public wo4(yo4 yo4Var, byte b) {
        this.a = b;
        this.b = yo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yo4 yo4Var = this.b;
        switch (b) {
            case 0:
                View view = yo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    xo4 xo4Var = yo4Var.s;
                    xo4Var.getClass();
                    System.currentTimeMillis();
                    xo4Var.c = false;
                    yo4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = yo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    xo4 xo4Var2 = yo4Var.s;
                    xo4Var2.b = false;
                    xo4Var2.a();
                    return;
                }
                return;
        }
    }
}
