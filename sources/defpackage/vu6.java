package defpackage;

import java.util.ArrayList;
public final class vu6 implements Runnable {
    public final byte a;
    public final wu6 b;

    public vu6(wu6 wu6Var, byte b) {
        this.a = b;
        this.b = wu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wu6 wu6Var = this.b;
        switch (b) {
            case 0:
                wu6Var.d();
                bm.f3(new vu6(wu6Var, (byte) 1));
                return;
            default:
                wu6Var.X = false;
                wu6Var.Y = false;
                wu6Var.Z = null;
                ArrayList arrayList = wu6Var.a0;
                wu6Var.a0 = null;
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
