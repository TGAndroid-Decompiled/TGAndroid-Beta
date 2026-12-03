package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class yt7 implements Runnable {
    public final byte a;
    public final fu7 b;
    public final int c;

    public yt7(fu7 fu7Var, int i, byte b) {
        this.a = b;
        this.b = fu7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fu7 fu7Var = this.b;
        switch (b) {
            case 0:
                fu7Var.getClass();
                es7.e().k(287, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 1:
                es7.e().k(287, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 2:
                es7.e().k(287, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 3:
                es7.e().k(287, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 4:
                if (fu7Var.J == 0) {
                    fu7Var.w.clear();
                    es7.e().k(258, new Object[0]);
                }
                es7.e().k(287, Integer.valueOf(fu7Var.currentAccount));
                fu7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 5:
                bm6 bm6Var = fu7Var.c;
                ArrayList arrayList = fu7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    u87 u87Var = (u87) arrayList.get(i2);
                    if (u87Var.J && Math.abs(u87Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) bm6Var.f(u87.B0(u87Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(u87Var.f1());
                            if (sparseArray.size() <= 0) {
                                bm6Var.l(u87.B0(u87Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(u87Var.f1()));
                        fu7Var.getMessagesStorage().F(arrayList2, u87.B0(u87Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    fu7Var.Z(false);
                    return;
                }
                return;
            case 6:
                fu7Var.getClass();
                bm6 bm6Var2 = new bm6();
                bm6Var2.k(0L, jze.a(Integer.valueOf(i)));
                fu7Var.M(bm6Var2, false);
                return;
            case 7:
                if (e21.a) {
                    ve4.b("set last online from other device = " + i);
                }
                fu7Var.M = i;
                return;
            default:
                fu7Var.h(i);
                return;
        }
    }
}
