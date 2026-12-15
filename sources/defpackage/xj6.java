package defpackage;

import java.util.ArrayList;
public final class xj6 implements Runnable {
    public final byte a;
    public final ck6 b;
    public final bk6 c;

    public xj6(ck6 ck6Var, bk6 bk6Var, byte b) {
        this.a = b;
        this.b = ck6Var;
        this.c = bk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bk6 bk6Var = this.c;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ck6Var.J;
                arrayList.remove(bk6Var);
                ck6Var.K.l(bk6Var.a);
                if (arrayList.isEmpty()) {
                    ck6.s();
                }
                sv7.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = ck6Var.J;
                arrayList2.remove(bk6Var);
                ck6Var.K.l(bk6Var.a);
                if (arrayList2.isEmpty()) {
                    ck6.s();
                }
                sv7.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = ck6Var.J;
                arrayList3.remove(bk6Var);
                ck6Var.K.l(bk6Var.a);
                if (arrayList3.isEmpty()) {
                    ck6.s();
                }
                sv7.e().k(286, new Object[0]);
                return;
        }
    }
}
