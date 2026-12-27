package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class w48 implements Runnable {
    public final byte a;
    public final c58 b;
    public final int c;

    public w48(c58 c58Var, int i, byte b) {
        this.a = b;
        this.b = c58Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        c58 c58Var = this.b;
        switch (b) {
            case 0:
                c58Var.getClass();
                e38.e().k(293, Integer.valueOf(c58Var.currentAccount));
                c58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                e38.e().k(293, Integer.valueOf(c58Var.currentAccount));
                c58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                e38.e().k(293, Integer.valueOf(c58Var.currentAccount));
                c58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                e38.e().k(293, Integer.valueOf(c58Var.currentAccount));
                c58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (c58Var.M == 0) {
                    c58Var.w.clear();
                    e38.e().k(264, new Object[0]);
                }
                e38.e().k(293, Integer.valueOf(c58Var.currentAccount));
                c58Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                fv6 fv6Var = c58Var.c;
                ArrayList arrayList = c58Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    vh7 vh7Var = (vh7) arrayList.get(i2);
                    if (vh7Var.J && Math.abs(vh7Var.i1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) fv6Var.f(vh7.E0(vh7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(vh7Var.i1());
                            if (sparseArray.size() <= 0) {
                                fv6Var.l(vh7.E0(vh7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(vh7Var.i1()));
                        c58Var.getMessagesStorage().G(arrayList2, vh7.E0(vh7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    c58Var.Z(false);
                    return;
                }
                return;
            case 6:
                c58Var.getClass();
                fv6 fv6Var2 = new fv6();
                fv6Var2.k(0L, j0h.a(Integer.valueOf(i)));
                c58Var.M(fv6Var2, false);
                return;
            case 7:
                if (a41.a) {
                    mk4.b("set last online from other device = " + i);
                }
                c58Var.P = i;
                return;
            default:
                c58Var.h(i);
                return;
        }
    }
}
