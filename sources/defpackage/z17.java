package defpackage;

import java.util.ArrayList;
public final class z17 implements Runnable {
    public final byte a;
    public final a27 b;

    public z17(a27 a27Var, byte b) {
        this.a = b;
        this.b = a27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a27 a27Var = this.b;
        switch (b) {
            case 0:
                a27Var.d();
                cn.g3(new z17(a27Var, (byte) 1));
                return;
            default:
                a27Var.X = false;
                a27Var.Y = false;
                a27Var.Z = null;
                ArrayList arrayList = a27Var.a0;
                a27Var.a0 = null;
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
