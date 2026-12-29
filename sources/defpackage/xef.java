package defpackage;

import android.os.SystemClock;
public final class xef {
    public final gj2 a;
    public final ref b;
    public final sef g;
    public final so4 h;
    public long m;
    public final h01 c = new h01();
    public final ur d = new ur();
    public final ur e = new ur();
    public final ny4 f = new ny4(16);
    public long i = -9223372036854775807L;
    public ahf l = ahf.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public xef(gj2 gj2Var, ref refVar, sef sefVar, so4 so4Var) {
        this.a = gj2Var;
        this.b = refVar;
        this.g = sefVar;
        this.h = so4Var;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        et4 et4Var;
        final gj2 gj2Var = this.a;
        bh3 bh3Var = (bh3) gj2Var.c;
        while (true) {
            ny4 ny4Var = this.f;
            if (ny4Var.c == 0) {
                return;
            }
            long f = ny4Var.f();
            Long l = (Long) this.e.n(f);
            ref refVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                refVar.e(2);
            }
            so4 so4Var = this.h;
            so4Var.b(1000 * f);
            long j4 = this.m;
            long a = so4Var.a();
            long j5 = so4Var.h;
            ref refVar2 = this.b;
            h01 h01Var = this.c;
            int a2 = refVar2.a(f, j, j2, j4, false, false, a, j5, h01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, h01Var.a);
            }
            boolean z2 = true;
            if (a2 != 0 && a2 != 1) {
                if (a2 != 2 && a2 != 3) {
                    if (a2 != 4) {
                        if (a2 == 5) {
                            return;
                        }
                        rfe.b(String.valueOf(a2));
                        return;
                    }
                    this.j = f;
                } else {
                    this.j = f;
                    ny4Var.k();
                    bh3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            gj2 gj2Var2 = gj2Var;
                            switch (b) {
                                case 0:
                                    ((bh3) gj2Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((bh3) gj2Var2.c).i.p0();
                                    return;
                            }
                        }
                    });
                    ((xgf) bh3Var.d.remove()).b();
                }
            } else {
                this.j = f;
                if (a2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                long k = ny4Var.k();
                ahf ahfVar = (ahf) this.d.n(k);
                if (ahfVar != null && !ahfVar.equals(ahf.d) && !ahfVar.equals(this.l)) {
                    this.l = ahfVar;
                    dt4 dt4Var = new dt4();
                    dt4Var.z = ahfVar.a;
                    dt4Var.A = ahfVar.b;
                    dt4Var.s = xn7.n("video/raw");
                    gj2Var.b = new et4(dt4Var);
                    bh3Var.j.execute(new ah3(gj2Var, ahfVar, (byte) 0));
                }
                if (z) {
                    j3 = System.nanoTime();
                } else {
                    j3 = h01Var.b;
                }
                long j6 = j3;
                if (refVar.e == 3) {
                    z2 = false;
                }
                refVar.e = 3;
                refVar.k.getClass();
                refVar.g = lbf.X(SystemClock.elapsedRealtime());
                if (z2 && bh3Var.f != null) {
                    bh3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            gj2 gj2Var2 = gj2Var;
                            switch (b) {
                                case 0:
                                    ((bh3) gj2Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((bh3) gj2Var2.c).i.p0();
                                    return;
                            }
                        }
                    });
                }
                et4 et4Var2 = (et4) gj2Var.b;
                if (et4Var2 == null) {
                    et4Var = new et4(new dt4());
                } else {
                    et4Var = et4Var2;
                }
                bh3Var.k.a(k, j6, et4Var, null);
                ((xgf) bh3Var.d.remove()).a(j6);
            }
        }
    }
}
