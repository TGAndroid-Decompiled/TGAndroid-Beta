package defpackage;

import android.view.View;
public final class yo4 implements Runnable {
    public final byte a;
    public final ap4 b;

    public yo4(ap4 ap4Var, byte b) {
        this.a = b;
        this.b = ap4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ap4 ap4Var = this.b;
        switch (b) {
            case 0:
                View view = ap4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    zo4 zo4Var = ap4Var.s;
                    zo4Var.getClass();
                    System.currentTimeMillis();
                    zo4Var.c = false;
                    ap4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = ap4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    zo4 zo4Var2 = ap4Var.s;
                    zo4Var2.b = false;
                    zo4Var2.a();
                    return;
                }
                return;
        }
    }
}
