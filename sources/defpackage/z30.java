package defpackage;

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;
public final class z30 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public z30(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        hhc hhcVar;
        switch (this.a) {
            case 0:
                k40 k40Var = (k40) this.d;
                long j = this.b;
                long j2 = this.c;
                if (k40Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    k40Var.p = j3;
                    k40Var.r = 0L;
                    k40Var.s = k40.r(j3);
                    k40Var.i();
                    return;
                }
                return;
            case 1:
                long j4 = this.b;
                long j5 = this.c;
                k40 k40Var2 = (k40) ((p30) this.d).c;
                if (j4 == k40Var2.o) {
                    k40Var2.n = null;
                    k40Var2.p += j5;
                    k40Var2.q = 0L;
                    k40Var2.i.removeCallbacks(k40Var2.D);
                    int i = k40Var2.G;
                    if (i == 10) {
                        k40Var2.c();
                        k40Var2.t();
                        k40Var2.l("cancelled");
                        return;
                    } else if (i == 9) {
                        k40Var2.c();
                        k40Var2.t();
                        return;
                    } else if (k40Var2.v) {
                        k40Var2.v = false;
                        k40Var2.i();
                        return;
                    } else if (i == 4) {
                        i40 i40Var = k40Var2.z;
                        if (i40Var == null) {
                            k40Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j6 = k40Var2.j();
                        k40Var2.r = 0L;
                        k40Var2.s = j6;
                        k40Var2.j.execute(new c(k40Var2, i40Var, (byte) 1));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((za2) this.d).j0(this.b, this.c);
                return;
            case 3:
                long j7 = this.b;
                ((ip3) this.d).l(j7, Math.max(120L, this.c - j7));
                return;
            case 4:
                qh7 qh7Var = (qh7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                qm6 qm6Var = qh7Var.L1;
                HashMap hashMap = qh7Var.N1;
                if (j8 != 0) {
                    String str = j9 + "_" + j8;
                    jh7 jh7Var = (jh7) hashMap.get(str);
                    if (jh7Var != null) {
                        qh7Var.P(jh7Var);
                        qh7Var.M1.remove(jh7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                jh7 jh7Var2 = (jh7) qm6Var.f(j9);
                if (jh7Var2 != null) {
                    qh7Var.P(jh7Var2);
                    qh7Var.K1.remove(jh7Var2);
                    qm6Var.l(j9);
                    return;
                }
                return;
            default:
                w5d w5dVar = (w5d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                w5dVar.h = j10;
                w5dVar.n = j11;
                ya yaVar = w5dVar.a;
                if (yaVar != null && (hhcVar = yaVar.h3) != null && yaVar.H) {
                    hhcVar.O(true);
                    return;
                }
                return;
        }
    }
}
