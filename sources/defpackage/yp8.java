package defpackage;
public final class yp8 implements Runnable {
    public final byte a;
    public final zp8 b;

    public yp8(zp8 zp8Var, byte b) {
        this.a = b;
        this.b = zp8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        zp8 zp8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                zp8Var.r();
                return;
            case 1:
                zp8Var.m(0L);
                return;
            case 2:
                yp8 yp8Var = zp8Var.L;
                jjc jjcVar = zp8Var.e;
                if (jjcVar != null && zp8Var.G != null) {
                    long S = jjcVar.S();
                    if (zp8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) zp8Var.getDuration());
                        if (!zp8Var.G.n1) {
                            zbb zbbVar = zp8Var.d;
                            if ((duration < zbbVar.Z || duration > zbbVar.a0) && System.currentTimeMillis() - zp8Var.K > 500) {
                                zp8Var.K = System.currentTimeMillis();
                                jjc jjcVar2 = zp8Var.e;
                                S = zp8Var.d.Z * ((float) zp8Var.getDuration());
                                jjcVar2.p0(S, false);
                                zp8Var.w(true);
                                zp8Var.y(true);
                                zp8Var.G.setProgress(zp8Var.e.S());
                            }
                        }
                        if (S < zp8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        zp8Var.w(z);
                        if (S >= zp8Var.J) {
                            z2 = false;
                        }
                        zp8Var.y(z2);
                        zp8Var.G.setProgress(zp8Var.e.S());
                    } else {
                        zp8Var.G.setProgress(zp8Var.e.S());
                    }
                    if (zp8Var.e.c0()) {
                        hl.r(yp8Var);
                        hl.e3(yp8Var, 1000.0f / hl.r);
                    }
                    zp8Var.J = S;
                    return;
                }
                return;
            case 3:
                yp8 yp8Var2 = zp8Var.M;
                if (zp8Var.E != null && zp8Var.e == null && zp8Var.y == null && zp8Var.G != null && !zp8Var.i()) {
                    long S2 = zp8Var.E.S();
                    zbb zbbVar2 = zp8Var.d;
                    if (zbbVar2 != null) {
                        float f = (float) S2;
                        float f2 = zbbVar2.E;
                        float f3 = (float) zbbVar2.C;
                        if ((f < f2 * f3 || f > zbbVar2.F * f3) && System.currentTimeMillis() - zp8Var.K > 500) {
                            zp8Var.K = System.currentTimeMillis();
                            jjc jjcVar3 = zp8Var.E;
                            zbb zbbVar3 = zp8Var.d;
                            S2 = zbbVar3.E * ((float) zbbVar3.C);
                            jjcVar3.p0(S2, false);
                        }
                    }
                    zp8Var.G.setProgress(S2);
                    if (zp8Var.E.c0()) {
                        hl.r(yp8Var2);
                        hl.e3(yp8Var2, 1000.0f / hl.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                yp8 yp8Var3 = zp8Var.N;
                if (zp8Var.y != null && zp8Var.e == null && !zp8Var.i() && zp8Var.G != null) {
                    long S3 = zp8Var.y.S();
                    zbb zbbVar4 = zp8Var.d;
                    if (zbbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = zbbVar4.s0;
                        float f6 = (float) zbbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > zbbVar4.t0 * f6) && System.currentTimeMillis() - zp8Var.K > 500) {
                            zp8Var.K = System.currentTimeMillis();
                            jjc jjcVar4 = zp8Var.y;
                            zbb zbbVar5 = zp8Var.d;
                            S3 = zbbVar5.s0 * ((float) zbbVar5.q0);
                            jjcVar4.p0(S3, false);
                            zp8Var.w(true);
                        }
                    }
                    zp8Var.G.setProgress(S3);
                    if (zp8Var.y.c0()) {
                        hl.r(yp8Var3);
                        hl.e3(yp8Var3, 1000.0f / hl.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                jic jicVar = zp8Var.n;
                if (jicVar != null) {
                    ug4 ug4Var = jicVar.b;
                    if (ug4Var != null) {
                        ug4Var.postRunnable(new sg4(ug4Var, (byte) 0));
                    }
                    jicVar.a = null;
                    zp8Var.removeView(zp8Var.n);
                    zp8Var.n = null;
                    return;
                }
                return;
        }
    }
}
