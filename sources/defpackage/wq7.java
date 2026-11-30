package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class wq7 implements Runnable {
    public final byte a;
    public final dr7 b;
    public final int c;

    public wq7(dr7 dr7Var, int i, byte b) {
        this.a = b;
        this.b = dr7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dr7 dr7Var = this.b;
        switch (b) {
            case 0:
                dr7Var.getClass();
                ep7.e().k(287, Integer.valueOf(dr7Var.currentAccount));
                dr7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 1:
                ep7.e().k(287, Integer.valueOf(dr7Var.currentAccount));
                dr7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 2:
                ep7.e().k(287, Integer.valueOf(dr7Var.currentAccount));
                dr7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 3:
                ep7.e().k(287, Integer.valueOf(dr7Var.currentAccount));
                dr7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 4:
                if (dr7Var.J == 0) {
                    dr7Var.w.clear();
                    ep7.e().k(258, new Object[0]);
                }
                ep7.e().k(287, Integer.valueOf(dr7Var.currentAccount));
                dr7Var.getNotificationCenter().k(148, Integer.valueOf(i));
                return;
            case 5:
                ej6 ej6Var = dr7Var.c;
                ArrayList arrayList = dr7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    y57 y57Var = (y57) arrayList.get(i2);
                    if (y57Var.J && Math.abs(y57Var.e1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) ej6Var.f(y57.B0(y57Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(y57Var.e1());
                            if (sparseArray.size() <= 0) {
                                ej6Var.l(y57.B0(y57Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(y57Var.e1()));
                        dr7Var.getMessagesStorage().F(arrayList2, y57.B0(y57Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    dr7Var.Z(false);
                    return;
                }
                return;
            case 6:
                dr7Var.getClass();
                ej6 ej6Var2 = new ej6();
                ej6Var2.k(0L, lve.a(Integer.valueOf(i)));
                dr7Var.M(ej6Var2, false);
                return;
            case 7:
                if (g11.a) {
                    yc4.b("set last online from other device = " + i);
                }
                dr7Var.M = i;
                return;
            default:
                dr7Var.h(i);
                return;
        }
    }
}
