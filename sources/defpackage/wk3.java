package defpackage;

import java.util.ArrayList;
public final class wk3 implements Runnable {
    public final byte a;
    public final xk3 b;

    public wk3(xk3 xk3Var, byte b) {
        this.a = b;
        this.b = xk3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk3 xk3Var = this.b;
        switch (b) {
            case 0:
                xk3Var.c = false;
                xk3Var.b.run();
                ArrayList arrayList = xk3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - xk3Var.f > 3600000) {
                    arrayList.clear();
                    xk3Var.e = false;
                    xk3Var.g = null;
                    xk3Var.a();
                    return;
                }
                return;
            default:
                xk3Var.i = false;
                return;
        }
    }
}
