package defpackage;

import java.util.ArrayList;
public final class wj6 implements Runnable {
    public final byte a;
    public final bk6 b;
    public final ak6 c;

    public wj6(bk6 bk6Var, ak6 ak6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = ak6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ak6 ak6Var = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = bk6Var.J;
                arrayList.remove(ak6Var);
                bk6Var.K.l(ak6Var.a);
                if (arrayList.isEmpty()) {
                    bk6.s();
                }
                rv7.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = bk6Var.J;
                arrayList2.remove(ak6Var);
                bk6Var.K.l(ak6Var.a);
                if (arrayList2.isEmpty()) {
                    bk6.s();
                }
                rv7.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = bk6Var.J;
                arrayList3.remove(ak6Var);
                bk6Var.K.l(ak6Var.a);
                if (arrayList3.isEmpty()) {
                    bk6.s();
                }
                rv7.e().k(286, new Object[0]);
                return;
        }
    }
}
