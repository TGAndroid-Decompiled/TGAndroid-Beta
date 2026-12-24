package defpackage;

import java.util.ArrayList;
public final class wq3 implements Runnable {
    public final byte a;
    public final xq3 b;

    public wq3(xq3 xq3Var, byte b) {
        this.a = b;
        this.b = xq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xq3 xq3Var = this.b;
        switch (b) {
            case 0:
                xq3Var.c = false;
                xq3Var.b.run();
                ArrayList arrayList = xq3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - xq3Var.f > 3600000) {
                    arrayList.clear();
                    xq3Var.e = false;
                    xq3Var.g = null;
                    xq3Var.a();
                    return;
                }
                return;
            default:
                xq3Var.i = false;
                return;
        }
    }
}
