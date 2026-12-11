package defpackage;

import java.util.ArrayList;
public final class zi6 implements Runnable {
    public final byte a;
    public final dj6 b;
    public final ArrayList c;

    public zi6(dj6 dj6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = dj6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    cj6 cj6Var = (cj6) arrayList2.get(i);
                    dj6Var.a.k(cj6Var.a, cj6Var);
                }
                am.f3(new zi6(dj6Var, arrayList, (byte) 1));
                return;
            default:
                dj6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    cj6 cj6Var2 = (cj6) arrayList.get(i2);
                    dj6Var.K.k(cj6Var2.a, cj6Var2);
                }
                dj6.q();
                ru7.e().k(286, new Object[0]);
                return;
        }
    }
}
