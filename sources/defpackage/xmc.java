package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class xmc {
    public final fj2 a;
    public final rmc b;
    public final vz0 c = new vz0();
    public final ar d = new ar();
    public final ar e = new ar();
    public final qw4 f;
    public final smc g;
    public final dn4 h;
    public long i;
    public long j;
    public long k;
    public foc l;
    public long m;

    public xmc(fj2 fj2Var, rmc rmcVar, smc smcVar, dn4 dn4Var) {
        this.a = fj2Var;
        this.b = rmcVar;
        this.g = smcVar;
        this.h = dn4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = foc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        or4 or4Var;
        final fj2 fj2Var = this.a;
        vf3 vf3Var = (vf3) fj2Var.c;
        while (true) {
            qw4 qw4Var = this.f;
            int i = qw4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) qw4Var.e)[qw4Var.a];
                Long l = (Long) this.e.m(j4);
                rmc rmcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    rmcVar.e(2);
                }
                dn4 dn4Var = this.h;
                dn4Var.b(1000 * j4);
                long j5 = this.m;
                long a = dn4Var.a();
                long j6 = dn4Var.h;
                rmc rmcVar2 = this.b;
                vz0 vz0Var = this.c;
                int a2 = rmcVar2.a(j4, j, j2, j5, false, false, a, j6, vz0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, vz0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            fpb.c(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        qw4Var.i();
                        vf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                fj2 fj2Var2 = fj2Var;
                                switch (b) {
                                    case 0:
                                        ((vf3) fj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((vf3) fj2Var2.c).i.w();
                                        return;
                                }
                            }
                        });
                        pr6 pr6Var = (pr6) vf3Var.d.remove();
                        sr6 sr6Var = pr6Var.c;
                        ar6 ar6Var = pr6Var.a;
                        int i2 = pr6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        ar6Var.c(i2);
                        Trace.endSection();
                        sr6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = qw4Var.i();
                    foc focVar = (foc) this.d.m(i3);
                    if (focVar != null && !focVar.equals(foc.d) && !focVar.equals(this.l)) {
                        this.l = focVar;
                        nr4 nr4Var = new nr4();
                        nr4Var.z = focVar.a;
                        nr4Var.A = focVar.b;
                        nr4Var.s = al7.n("video/raw");
                        fj2Var.b = new or4(nr4Var);
                        vf3Var.j.execute(new dx2(fj2Var, focVar, (byte) 28));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = vz0Var.b;
                    }
                    long j7 = j3;
                    if (rmcVar.e == 3) {
                        z2 = false;
                    }
                    rmcVar.e = 3;
                    rmcVar.k.getClass();
                    rmcVar.g = dkc.T(SystemClock.elapsedRealtime());
                    if (z2 && vf3Var.f != null) {
                        vf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                fj2 fj2Var2 = fj2Var;
                                switch (b) {
                                    case 0:
                                        ((vf3) fj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((vf3) fj2Var2.c).i.w();
                                        return;
                                }
                            }
                        });
                    }
                    or4 or4Var2 = (or4) fj2Var.b;
                    if (or4Var2 == null) {
                        or4Var = new or4(new nr4());
                    } else {
                        or4Var = or4Var2;
                    }
                    vf3Var.k.b(i3, j7, or4Var, null);
                    pr6 pr6Var2 = (pr6) vf3Var.d.remove();
                    pr6Var2.c.S0(pr6Var2.a, pr6Var2.b, j7);
                }
            } else {
                ka5.n();
                return;
            }
        }
    }
}
