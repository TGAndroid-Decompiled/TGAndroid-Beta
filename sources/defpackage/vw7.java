package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
public final class vw7 implements Runnable {
    public final byte a;
    public final cx7 b;
    public final int c;

    public vw7(cx7 cx7Var, int i, byte b) {
        this.a = b;
        this.b = cx7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cx7 cx7Var = this.b;
        switch (b) {
            case 0:
                cx7Var.getClass();
                dv7.e().k(289, Integer.valueOf(cx7Var.currentAccount));
                cx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 1:
                dv7.e().k(289, Integer.valueOf(cx7Var.currentAccount));
                cx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 2:
                dv7.e().k(289, Integer.valueOf(cx7Var.currentAccount));
                cx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 3:
                dv7.e().k(289, Integer.valueOf(cx7Var.currentAccount));
                cx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 4:
                if (cx7Var.J == 0) {
                    cx7Var.w.clear();
                    dv7.e().k(260, new Object[0]);
                }
                dv7.e().k(289, Integer.valueOf(cx7Var.currentAccount));
                cx7Var.getNotificationCenter().k(150, Integer.valueOf(i));
                return;
            case 5:
                wn6 wn6Var = cx7Var.c;
                ArrayList arrayList = cx7Var.a;
                int i2 = 0;
                boolean z = false;
                while (i2 < arrayList.size()) {
                    pa7 pa7Var = (pa7) arrayList.get(i2);
                    if (pa7Var.J && Math.abs(pa7Var.f1()) == i) {
                        arrayList.remove(i2);
                        SparseArray sparseArray = (SparseArray) wn6Var.f(pa7.B0(pa7Var.k));
                        if (sparseArray != null) {
                            sparseArray.remove(pa7Var.f1());
                            if (sparseArray.size() <= 0) {
                                wn6Var.l(pa7.B0(pa7Var.k));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Integer.valueOf(pa7Var.f1()));
                        cx7Var.getMessagesStorage().F(arrayList2, pa7.B0(pa7Var.k));
                        i2--;
                        z = true;
                    }
                    i2++;
                }
                if (z) {
                    cx7Var.Z(false);
                    return;
                }
                return;
            case 6:
                cx7Var.getClass();
                wn6 wn6Var2 = new wn6();
                wn6Var2.k(0L, z1f.a(Integer.valueOf(i)));
                cx7Var.M(wn6Var2, false);
                return;
            case 7:
                if (o21.a) {
                    mf4.b("set last online from other device = " + i);
                }
                cx7Var.M = i;
                return;
            default:
                cx7Var.h(i);
                return;
        }
    }
}
