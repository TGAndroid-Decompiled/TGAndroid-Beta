package defpackage;

import java.util.ArrayList;
public final class ww3 {
    public final byte a;
    public final Object b;

    public ww3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        xa xaVar;
        byte b = this.a;
        int i2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((yw3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((ww3) obj2).a(i, z);
                }
                return;
            case 1:
                d65 d65Var = (d65) obj;
                d65Var.h++;
                int i4 = d65Var.j;
                if (!z) {
                    i2 = -1;
                }
                d65Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                wrf wrfVar = (wrf) obj;
                oca ocaVar = wrfVar.w;
                if ((i == 1 || i == 3) && (xaVar = wrfVar.a) != null) {
                    wrfVar.s = z;
                    xaVar.removeCallbacks(ocaVar);
                    ocaVar.run();
                    return;
                }
                return;
        }
    }
}
