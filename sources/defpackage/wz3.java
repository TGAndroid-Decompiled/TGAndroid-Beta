package defpackage;

import java.util.ArrayList;
public final class wz3 {
    public final byte a;
    public final Object b;

    public wz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        int i2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((yz3) obj).b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((wz3) obj2).a(i, z);
                }
                return;
            case 1:
                ea5 ea5Var = (ea5) obj;
                ea5Var.h++;
                int i4 = ea5Var.j;
                if (!z) {
                    i2 = -1;
                }
                ea5Var.j = i4 + i2;
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            default:
                pxe pxeVar = (pxe) obj;
                d3b d3bVar = pxeVar.w;
                if ((i == 1 || i == 3) && (zaVar = pxeVar.a) != null) {
                    pxeVar.s = z;
                    zaVar.removeCallbacks(d3bVar);
                    d3bVar.run();
                    return;
                }
                return;
        }
    }
}
