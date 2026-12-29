package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class xy7 implements Runnable {
    public final byte a;
    public final dz7 b;
    public final int c;

    public xy7(dz7 dz7Var, int i, byte b) {
        this.a = b;
        this.b = dz7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dz7 dz7Var = this.b;
        switch (b) {
            case 0:
                dz7Var.getClass();
                ex7.e().k(293, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                ex7.e().k(293, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                ex7.e().k(293, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                ex7.e().k(293, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (dz7Var.M == 0) {
                    dz7Var.w.clear();
                    ex7.e().k(264, new Object[0]);
                }
                ex7.e().k(293, Integer.valueOf(dz7Var.currentAccount));
                dz7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                sp6 sp6Var = dz7Var.c;
                ArrayList arrayList = dz7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    dc7 dc7Var = (dc7) arrayList.get(i2);
                    if (dc7Var.J && Math.abs(dc7Var.j1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) sp6Var.f(dc7.E0(dc7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(dc7Var.j1());
                            if (sparseArray.size() <= 0) {
                                sp6Var.l(dc7.E0(dc7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(dc7Var.j1()));
                        dz7Var.getMessagesStorage().H(arrayList2, dc7.E0(dc7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    dz7Var.Z(false);
                    return;
                }
                return;
            case 6:
                dz7Var.getClass();
                sp6 sp6Var2 = new sp6();
                sp6Var2.k(0L, suh.a(Integer.valueOf(i)));
                dz7Var.M(sp6Var2, false);
                return;
            case 7:
                if (z21.a) {
                    ug4.b("set last online from other device = " + i);
                }
                dz7Var.P = i;
                return;
            default:
                dz7Var.h(i);
                return;
        }
    }
}
