package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class vy4 implements v94, l05, cj0 {
    public final rz4 a;

    public vy4(rz4 rz4Var) {
        this.a = rz4Var;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        eoa eoaVar = this.a.u2;
        if (eoaVar != null) {
            eoaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void b(gj0 gj0Var, List list) {
        int i;
        rz4 rz4Var = this.a;
        ArrayList arrayList = rz4Var.g2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            kr8 kr8Var = (kr8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    iy4 iy4Var = (iy4) obj;
                    if (iy4Var.h() != null && iy4Var.h().equals(kr8Var.c)) {
                        iy4Var.h = kr8Var;
                        if (iy4Var.f() > j) {
                            j = iy4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((iy4) obj2).g = j;
        }
        hm.c3(new qi4(rz4Var, (byte) 19));
    }

    @Override
    public final int i() {
        return brb.v0(brb.b6, this.a.J0);
    }

    @Override
    public final void X(float f, int i) {
    }
}
