package defpackage;

import android.os.SystemClock;
public final class zzc {
    public final la7 a;
    public final tzc b;
    public final uzc g;
    public final ts4 h;
    public long m;
    public final n11 c = new n11();
    public final js d = new js();
    public final js e = new js();
    public final q25 f = new q25(16);
    public long i = -9223372036854775807L;
    public a2d l = a2d.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public zzc(la7 la7Var, tzc tzcVar, uzc uzcVar, ts4 ts4Var) {
        this.a = la7Var;
        this.b = tzcVar;
        this.g = uzcVar;
        this.h = ts4Var;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        gx4 gx4Var;
        final la7 la7Var = this.a;
        ck3 ck3Var = (ck3) la7Var.c;
        while (true) {
            q25 q25Var = this.f;
            if (q25Var.c == 0) {
                return;
            }
            long f = q25Var.f();
            Long l = (Long) this.e.n(f);
            tzc tzcVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                tzcVar.e(2);
            }
            ts4 ts4Var = this.h;
            ts4Var.b(1000 * f);
            long j4 = this.m;
            long a = ts4Var.a();
            long j5 = ts4Var.h;
            tzc tzcVar2 = this.b;
            n11 n11Var = this.c;
            int a2 = tzcVar2.a(f, j, j2, j4, false, false, a, j5, n11Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, n11Var.a);
            }
            boolean z2 = true;
            if (a2 != 0 && a2 != 1) {
                if (a2 != 2 && a2 != 3) {
                    if (a2 != 4) {
                        if (a2 == 5) {
                            return;
                        }
                        qac.g(String.valueOf(a2));
                        return;
                    }
                    this.j = f;
                } else {
                    this.j = f;
                    q25Var.k();
                    ck3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            la7 la7Var2 = la7Var;
                            switch (b) {
                                case 0:
                                    ((ck3) la7Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((ck3) la7Var2.c).i.h0();
                                    return;
                            }
                        }
                    });
                    ((x1d) ck3Var.d.remove()).b();
                }
            } else {
                this.j = f;
                if (a2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                long k = q25Var.k();
                a2d a2dVar = (a2d) this.d.n(k);
                if (a2dVar != null && !a2dVar.equals(a2d.d) && !a2dVar.equals(this.l)) {
                    this.l = a2dVar;
                    fx4 fx4Var = new fx4();
                    fx4Var.z = a2dVar.a;
                    fx4Var.A = a2dVar.b;
                    fx4Var.s = lt7.n("video/raw");
                    la7Var.b = new gx4(fx4Var);
                    ck3Var.j.execute(new bk3(la7Var, a2dVar, (byte) 0));
                }
                if (z) {
                    j3 = System.nanoTime();
                } else {
                    j3 = n11Var.b;
                }
                long j6 = j3;
                if (tzcVar.e == 3) {
                    z2 = false;
                }
                tzcVar.e = 3;
                tzcVar.k.getClass();
                tzcVar.g = swc.X(SystemClock.elapsedRealtime());
                if (z2 && ck3Var.f != null) {
                    ck3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            la7 la7Var2 = la7Var;
                            switch (b) {
                                case 0:
                                    ((ck3) la7Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((ck3) la7Var2.c).i.h0();
                                    return;
                            }
                        }
                    });
                }
                gx4 gx4Var2 = (gx4) la7Var.b;
                if (gx4Var2 == null) {
                    gx4Var = new gx4(new fx4());
                } else {
                    gx4Var = gx4Var2;
                }
                ck3Var.k.a(k, j6, gx4Var, null);
                ((x1d) ck3Var.d.remove()).a(j6);
            }
        }
    }
}
