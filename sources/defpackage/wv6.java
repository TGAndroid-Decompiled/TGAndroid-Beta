package defpackage;

import java.util.ArrayList;
public final class wv6 implements Runnable {
    public final byte a;
    public final xv6 b;

    public wv6(xv6 xv6Var, byte b) {
        this.a = b;
        this.b = xv6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xv6 xv6Var = this.b;
        switch (b) {
            case 0:
                xv6Var.d();
                bm.g3(new wv6(xv6Var, (byte) 1));
                return;
            default:
                xv6Var.X = false;
                xv6Var.Y = false;
                xv6Var.Z = null;
                ArrayList arrayList = xv6Var.a0;
                xv6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    return;
                }
                return;
        }
    }
}
