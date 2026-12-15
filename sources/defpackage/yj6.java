package defpackage;

import java.util.ArrayList;
public final class yj6 implements Runnable {
    public final byte a;
    public final ck6 b;
    public final ArrayList c;

    public yj6(ck6 ck6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ck6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ck6 ck6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = ck6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    bk6 bk6Var = (bk6) arrayList2.get(i);
                    ck6Var.a.k(bk6Var.a, bk6Var);
                }
                bm.f3(new yj6(ck6Var, arrayList, (byte) 1));
                return;
            default:
                ck6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bk6 bk6Var2 = (bk6) arrayList.get(i2);
                    ck6Var.K.k(bk6Var2.a, bk6Var2);
                }
                ck6.q();
                sv7.e().k(286, new Object[0]);
                return;
        }
    }
}
