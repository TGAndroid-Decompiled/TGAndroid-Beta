package defpackage;

import java.util.ArrayList;
public final class xj6 implements Runnable {
    public final byte a;
    public final bk6 b;
    public final ArrayList c;

    public xj6(bk6 bk6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = bk6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    ak6 ak6Var = (ak6) arrayList2.get(i);
                    bk6Var.a.k(ak6Var.a, ak6Var);
                }
                bm.f3(new xj6(bk6Var, arrayList, (byte) 1));
                return;
            default:
                bk6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ak6 ak6Var2 = (ak6) arrayList.get(i2);
                    bk6Var.K.k(ak6Var2.a, ak6Var2);
                }
                bk6.q();
                rv7.e().k(286, new Object[0]);
                return;
        }
    }
}
