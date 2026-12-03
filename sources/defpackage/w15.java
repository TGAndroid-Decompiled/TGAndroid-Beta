package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class w15 {
    public final f25 a;

    public w15(f25 f25Var) {
        this.a = f25Var;
    }

    public final void a() {
        int i;
        f25 f25Var = this.a;
        ArrayList arrayList = f25Var.c;
        ArrayList arrayList2 = f25Var.G;
        long j = f25Var.v;
        long j2 = f25.I;
        if (j != j2) {
            f25Var.v = j2;
            f25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = wtb.Em + uub.b;
        if (f25Var.u != j3) {
            f25Var.u = j3;
            i |= 16;
        }
        Iterator it = f25Var.n.iterator();
        while (it.hasNext()) {
            if (((mc9) it.next()).d0()) {
                f25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (a0e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                d25 d25Var = (d25) arrayList2.get(i2);
                d25Var.a.a(d25Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            e25 e25Var = (e25) arrayList.get(i3);
            if (a0e.a(i, 32)) {
                u15 u15Var = e25Var.b;
                w25 w25Var = f25.H;
                if (!Objects.equals(u15Var.b, w25Var)) {
                    u15Var.b = w25Var;
                    u15Var.g(w25Var);
                }
            }
            if (a0e.a(i, 16)) {
                e25Var.b.updateColors();
            }
            e25Var.b.invalidateSelf();
            e25Var.a.invalidate();
            e25Var.h = true;
        }
        f25Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w15.b():void");
    }
}
