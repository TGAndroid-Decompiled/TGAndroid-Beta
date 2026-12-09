package defpackage;

import java.util.ArrayList;
public final class zi6 implements Runnable {
    public final byte a;
    public final ej6 b;
    public final dj6 c;

    public zi6(ej6 ej6Var, dj6 dj6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
        this.c = dj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dj6 dj6Var = this.c;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ej6Var.J;
                arrayList.remove(dj6Var);
                ej6Var.K.l(dj6Var.a);
                if (arrayList.isEmpty()) {
                    ej6.s();
                }
                dv7.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = ej6Var.J;
                arrayList2.remove(dj6Var);
                ej6Var.K.l(dj6Var.a);
                if (arrayList2.isEmpty()) {
                    ej6.s();
                }
                dv7.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = ej6Var.J;
                arrayList3.remove(dj6Var);
                ej6Var.K.l(dj6Var.a);
                if (arrayList3.isEmpty()) {
                    ej6.s();
                }
                dv7.e().k(286, new Object[0]);
                return;
        }
    }
}
