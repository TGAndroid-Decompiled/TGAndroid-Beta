package defpackage;

import java.util.ArrayList;
public final class zl3 implements Runnable {
    public final byte a;
    public final am3 b;

    public zl3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                am3Var.c = false;
                am3Var.b.run();
                ArrayList arrayList = am3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - am3Var.f > 3600000) {
                    arrayList.clear();
                    am3Var.e = false;
                    am3Var.g = null;
                    am3Var.a();
                    return;
                }
                return;
            default:
                am3Var.i = false;
                return;
        }
    }
}
