package defpackage;

import java.util.HashMap;
import org.telegram.utils.recorder.audio.c;
public final class w30 implements Runnable {
    public final byte a;
    public final long b;
    public final long c;
    public final Object d;

    public w30(Object obj, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
    }

    @Override
    public final void run() {
        ncc nccVar;
        switch (this.a) {
            case 0:
                h40 h40Var = (h40) this.d;
                long j = this.b;
                long j2 = this.c;
                if (h40Var.G == 7) {
                    long j3 = ((j - j2) * 48000) / 1000;
                    h40Var.p = j3;
                    h40Var.r = 0L;
                    h40Var.s = h40.r(j3);
                    h40Var.i();
                    return;
                }
                return;
            case 1:
                long j4 = this.b;
                long j5 = this.c;
                h40 h40Var2 = (h40) ((m30) this.d).c;
                if (j4 == h40Var2.o) {
                    h40Var2.n = null;
                    h40Var2.p += j5;
                    h40Var2.q = 0L;
                    h40Var2.i.removeCallbacks(h40Var2.D);
                    int i = h40Var2.G;
                    if (i == 10) {
                        h40Var2.c();
                        h40Var2.t();
                        h40Var2.l("cancelled");
                        return;
                    } else if (i == 9) {
                        h40Var2.c();
                        h40Var2.t();
                        return;
                    } else if (h40Var2.v) {
                        h40Var2.v = false;
                        h40Var2.i();
                        return;
                    } else if (i == 4) {
                        f40 f40Var = h40Var2.z;
                        if (f40Var == null) {
                            h40Var2.g(new IllegalStateException("Output generation is missing"));
                            return;
                        }
                        long j6 = h40Var2.j();
                        h40Var2.r = 0L;
                        h40Var2.s = j6;
                        h40Var2.j.execute(new c(h40Var2, f40Var, (byte) 1));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                ((ja2) this.d).j0(this.b, this.c);
                return;
            case 3:
                long j7 = this.b;
                ((io3) this.d).l(j7, Math.max(120L, this.c - j7));
                return;
            case 4:
                ye7 ye7Var = (ye7) this.d;
                long j8 = this.b;
                long j9 = this.c;
                zj6 zj6Var = ye7Var.J1;
                HashMap hashMap = ye7Var.L1;
                if (j8 != 0) {
                    String str = j9 + "_" + j8;
                    re7 re7Var = (re7) hashMap.get(str);
                    if (re7Var != null) {
                        ye7Var.P(re7Var);
                        ye7Var.K1.remove(re7Var);
                        hashMap.remove(str);
                        return;
                    }
                    return;
                }
                re7 re7Var2 = (re7) zj6Var.f(j9);
                if (re7Var2 != null) {
                    ye7Var.P(re7Var2);
                    ye7Var.I1.remove(re7Var2);
                    zj6Var.l(j9);
                    return;
                }
                return;
            default:
                q0d q0dVar = (q0d) this.d;
                long j10 = this.b;
                long j11 = this.c;
                q0dVar.h = j10;
                q0dVar.n = j11;
                wa waVar = q0dVar.a;
                if (waVar != null && (nccVar = waVar.g3) != null && waVar.H) {
                    nccVar.O(true);
                    return;
                }
                return;
        }
    }
}
