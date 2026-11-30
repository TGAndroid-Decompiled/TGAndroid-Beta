package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class zic {
    public final vz6 a;
    public final tic b;
    public final sy0 c = new sy0();
    public final iq d = new iq();
    public final iq e = new iq();
    public final mu4 f;
    public final uic g;
    public final al4 h;
    public long i;
    public long j;
    public long k;
    public fkc l;
    public long m;

    public zic(vz6 vz6Var, tic ticVar, uic uicVar, al4 al4Var) {
        this.a = vz6Var;
        this.b = ticVar;
        this.g = uicVar;
        this.h = al4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = fkc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        np4 np4Var;
        final vz6 vz6Var = this.a;
        be3 be3Var = (be3) vz6Var.c;
        while (true) {
            mu4 mu4Var = this.f;
            int i = mu4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) mu4Var.e)[mu4Var.a];
                Long l = (Long) this.e.j(j4);
                tic ticVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    ticVar.e(2);
                }
                al4 al4Var = this.h;
                al4Var.b(1000 * j4);
                long j5 = this.m;
                long a = al4Var.a();
                long j6 = al4Var.h;
                tic ticVar2 = this.b;
                sy0 sy0Var = this.c;
                int a2 = ticVar2.a(j4, j, j2, j5, false, false, a, j6, sy0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, sy0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            llb.g(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        mu4Var.i();
                        be3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                vz6 vz6Var2 = vz6Var;
                                switch (b) {
                                    case 0:
                                        ((be3) vz6Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((be3) vz6Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                        gp6 gp6Var = (gp6) be3Var.d.remove();
                        jp6 jp6Var = gp6Var.c;
                        qo6 qo6Var = gp6Var.a;
                        int i2 = gp6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        qo6Var.c(i2);
                        Trace.endSection();
                        jp6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = mu4Var.i();
                    fkc fkcVar = (fkc) this.d.j(i3);
                    if (fkcVar != null && !fkcVar.equals(fkc.d) && !fkcVar.equals(this.l)) {
                        this.l = fkcVar;
                        mp4 mp4Var = new mp4();
                        mp4Var.z = fkcVar.a;
                        mp4Var.A = fkcVar.b;
                        mp4Var.s = oi7.n("video/raw");
                        vz6Var.b = new np4(mp4Var);
                        be3Var.j.execute(new mv2(vz6Var, fkcVar, (byte) 29));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = sy0Var.b;
                    }
                    long j7 = j3;
                    if (ticVar.e == 3) {
                        z2 = false;
                    }
                    ticVar.e = 3;
                    ticVar.k.getClass();
                    ticVar.g = egc.T(SystemClock.elapsedRealtime());
                    if (z2 && be3Var.f != null) {
                        be3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                vz6 vz6Var2 = vz6Var;
                                switch (b) {
                                    case 0:
                                        ((be3) vz6Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((be3) vz6Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                    }
                    np4 np4Var2 = (np4) vz6Var.b;
                    if (np4Var2 == null) {
                        np4Var = new np4(new mp4());
                    } else {
                        np4Var = np4Var2;
                    }
                    be3Var.k.b(i3, j7, np4Var, null);
                    gp6 gp6Var2 = (gp6) be3Var.d.remove();
                    gp6Var2.c.S0(gp6Var2.a, gp6Var2.b, j7);
                }
            } else {
                d85.m();
                return;
            }
        }
    }
}
