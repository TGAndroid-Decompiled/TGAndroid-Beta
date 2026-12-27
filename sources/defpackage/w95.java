package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class w95 {
    public final ea5 a;

    public w95(ea5 ea5Var) {
        this.a = ea5Var;
    }

    public final void a() {
        int i;
        ea5 ea5Var = this.a;
        ArrayList arrayList = ea5Var.c;
        ArrayList arrayList2 = ea5Var.G;
        long j = ea5Var.v;
        long j2 = ea5.I;
        if (j != j2) {
            ea5Var.v = j2;
            ea5Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = ord.wm + qsd.b;
        if (ea5Var.u != j3) {
            ea5Var.u = j3;
            i |= 16;
        }
        Iterator it = ea5Var.n.iterator();
        while (it.hasNext()) {
            if (((oo9) it.next()).f0()) {
                ea5Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (e1g.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ca5 ca5Var = (ca5) arrayList2.get(i2);
                ca5Var.a.a(ca5Var.b.c());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            da5 da5Var = (da5) arrayList.get(i3);
            if (e1g.a(i, 32)) {
                u95 u95Var = da5Var.b;
                va5 va5Var = ea5.H;
                if (!Objects.equals(u95Var.b, va5Var)) {
                    u95Var.b = va5Var;
                    u95Var.g(va5Var);
                }
            }
            if (e1g.a(i, 16)) {
                da5Var.b.updateColors();
            }
            da5Var.b.invalidateSelf();
            da5Var.a.invalidate();
            da5Var.h = true;
        }
        ea5Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w95.b():void");
    }
}
