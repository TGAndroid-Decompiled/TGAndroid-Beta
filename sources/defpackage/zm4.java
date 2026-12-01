package defpackage;

import android.view.View;
public final class zm4 implements Runnable {
    public final byte a;
    public final bn4 b;

    public zm4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                View view = bn4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    an4 an4Var = bn4Var.s;
                    an4Var.getClass();
                    System.currentTimeMillis();
                    an4Var.c = false;
                    bn4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = bn4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    an4 an4Var2 = bn4Var.s;
                    an4Var2.b = false;
                    an4Var2.a();
                    return;
                }
                return;
        }
    }
}
