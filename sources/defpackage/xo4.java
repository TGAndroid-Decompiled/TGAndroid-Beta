package defpackage;

import android.view.View;
public final class xo4 implements Runnable {
    public final byte a;
    public final zo4 b;

    public xo4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                View view = zo4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    yo4 yo4Var = zo4Var.s;
                    yo4Var.getClass();
                    System.currentTimeMillis();
                    yo4Var.c = false;
                    zo4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = zo4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    yo4 yo4Var2 = zo4Var.s;
                    yo4Var2.b = false;
                    yo4Var2.a();
                    return;
                }
                return;
        }
    }
}
