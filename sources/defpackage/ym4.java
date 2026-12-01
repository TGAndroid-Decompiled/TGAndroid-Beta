package defpackage;

import android.view.View;
public final class ym4 implements Runnable {
    public final byte a;
    public final an4 b;

    public ym4(an4 an4Var, byte b) {
        this.a = b;
        this.b = an4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        an4 an4Var = this.b;
        switch (b) {
            case 0:
                View view = an4Var.m;
                if (view.getWindowVisibility() == 0 && view.isShown()) {
                    zm4 zm4Var = an4Var.s;
                    zm4Var.getClass();
                    System.currentTimeMillis();
                    zm4Var.c = false;
                    an4Var.s.a();
                    return;
                }
                return;
            default:
                View view2 = an4Var.m;
                if (view2.getWindowVisibility() == 0 && view2.isShown()) {
                    zm4 zm4Var2 = an4Var.s;
                    zm4Var2.b = false;
                    zm4Var2.a();
                    return;
                }
                return;
        }
    }
}
