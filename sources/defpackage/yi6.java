package defpackage;

import java.util.ArrayList;
public final class yi6 implements Runnable {
    public final byte a;
    public final dj6 b;
    public final cj6 c;

    public yi6(dj6 dj6Var, cj6 cj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = cj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cj6 cj6Var = this.c;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = dj6Var.J;
                arrayList.remove(cj6Var);
                dj6Var.K.l(cj6Var.a);
                if (arrayList.isEmpty()) {
                    dj6.s();
                }
                ru7.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = dj6Var.J;
                arrayList2.remove(cj6Var);
                dj6Var.K.l(cj6Var.a);
                if (arrayList2.isEmpty()) {
                    dj6.s();
                }
                ru7.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = dj6Var.J;
                arrayList3.remove(cj6Var);
                dj6Var.K.l(cj6Var.a);
                if (arrayList3.isEmpty()) {
                    dj6.s();
                }
                ru7.e().k(286, new Object[0]);
                return;
        }
    }
}
