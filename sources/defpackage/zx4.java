package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class zx4 implements b94, pz4, ci0 {
    public final vy4 a;

    public zx4(vy4 vy4Var) {
        this.a = vy4Var;
    }

    @Override
    public final void b(gi0 gi0Var, List list) {
        int i;
        vy4 vy4Var = this.a;
        ArrayList arrayList = vy4Var.g2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            cr8 cr8Var = (cr8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mx4 mx4Var = (mx4) obj;
                    if (mx4Var.h() != null && mx4Var.h().equals(cr8Var.c)) {
                        mx4Var.h = cr8Var;
                        if (mx4Var.f() > j) {
                            j = mx4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((mx4) obj2).g = j;
        }
        gl.d3(new lm4(vy4Var, (byte) 14));
    }

    @Override
    public final int h() {
        return pqb.v0(pqb.b6, this.a.J0);
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        vna vnaVar = this.a.u2;
        if (vnaVar != null) {
            vnaVar.setTitlesAlpha(f);
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
