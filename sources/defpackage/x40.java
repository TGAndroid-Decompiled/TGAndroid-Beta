package defpackage;

import java.util.HashMap;
public final class x40 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public x40(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        f8f f8fVar;
        byte b = this.a;
        long j = this.c;
        long j2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                j50 j50Var = (j50) obj;
                if (j50Var.G == 7) {
                    long j3 = ((j2 - j) * 48000) / 1000;
                    j50Var.p = j3;
                    j50Var.r = 0L;
                    j50Var.s = j50.t(j3);
                    j50Var.j();
                    return;
                }
                return;
            case 1:
                j50 j50Var2 = (j50) ((n40) obj).c;
                if (j2 == j50Var2.o) {
                    j50Var2.n = null;
                    j50Var2.p += j;
                    j50Var2.q = 0L;
                    j50Var2.i.removeCallbacks(j50Var2.D);
                    int i = j50Var2.G;
                    if (i == 10) {
                        j50Var2.c();
                        j50Var2.v();
                        j50Var2.m("cancelled");
                        return;
                    } else if (i == 9) {
                        j50Var2.c();
                        j50Var2.v();
                        return;
                    } else if (j50Var2.v) {
                        j50Var2.v = false;
                        j50Var2.j();
                        return;
                    } else if (i == 4) {
                        j50Var2.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((bb2) obj).r0(j2, j);
                return;
            case 3:
                ((nq3) obj).f(j2, Math.max(120L, j - j2));
                return;
            case 4:
                mk7 mk7Var = (mk7) obj;
                sp6 sp6Var = mk7Var.O1;
                HashMap hashMap = mk7Var.Q1;
                if (j2 != 0) {
                    String str = j + "_" + j2;
                    ek7 ek7Var = (ek7) hashMap.get(str);
                    if (ek7Var != null) {
                        mk7Var.P(ek7Var);
                        mk7Var.P1.remove(ek7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                ek7 ek7Var2 = (ek7) sp6Var.f(j);
                if (ek7Var2 != null) {
                    mk7Var.P(ek7Var2);
                    mk7Var.N1.remove(ek7Var2);
                    sp6Var.l(j);
                    return;
                }
                return;
            default:
                vyf vyfVar = (vyf) obj;
                vyfVar.h = j2;
                vyfVar.n = j;
                xa xaVar = vyfVar.a;
                if (xaVar != null && (f8fVar = xaVar.j3) != null && xaVar.K) {
                    f8fVar.O(true);
                    return;
                }
                return;
        }
    }
}
