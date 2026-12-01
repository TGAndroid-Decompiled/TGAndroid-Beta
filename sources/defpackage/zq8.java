package defpackage;
public final class zq8 implements Runnable {
    public final byte a;
    public final ar8 b;

    public zq8(ar8 ar8Var, byte b) {
        this.a = b;
        this.b = ar8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        ar8 ar8Var = this.b;
        switch (b) {
            case 0:
                ar8Var.r();
                return;
            case 1:
                ar8Var.m(0L);
                return;
            case 2:
                zq8 zq8Var = ar8Var.L;
                lkc lkcVar = ar8Var.e;
                if (lkcVar != null && ar8Var.G != null) {
                    long S = lkcVar.S();
                    if (ar8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) ar8Var.getDuration());
                        if (!ar8Var.G.n1) {
                            zcb zcbVar = ar8Var.d;
                            if ((duration < zcbVar.Z || duration > zcbVar.a0) && System.currentTimeMillis() - ar8Var.K > 500) {
                                ar8Var.K = System.currentTimeMillis();
                                lkc lkcVar2 = ar8Var.e;
                                S = ar8Var.d.Z * ((float) ar8Var.getDuration());
                                lkcVar2.p0(S, false);
                                ar8Var.w(true);
                                ar8Var.y(true);
                                ar8Var.G.setProgress(ar8Var.e.S());
                            }
                        }
                        if (S < ar8Var.J) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ar8Var.w(z);
                        if (S >= ar8Var.J) {
                            z2 = false;
                        }
                        ar8Var.y(z2);
                        ar8Var.G.setProgress(ar8Var.e.S());
                    } else {
                        ar8Var.G.setProgress(ar8Var.e.S());
                    }
                    if (ar8Var.e.c0()) {
                        gl.r(zq8Var);
                        gl.e3(zq8Var, 1000.0f / gl.r);
                    }
                    ar8Var.J = S;
                    return;
                }
                return;
            case 3:
                zq8 zq8Var2 = ar8Var.M;
                if (ar8Var.E != null && ar8Var.e == null && ar8Var.y == null && ar8Var.G != null && !ar8Var.i()) {
                    long S2 = ar8Var.E.S();
                    zcb zcbVar2 = ar8Var.d;
                    if (zcbVar2 != null) {
                        float f = (float) S2;
                        float f2 = zcbVar2.E;
                        float f3 = (float) zcbVar2.C;
                        if ((f < f2 * f3 || f > zcbVar2.F * f3) && System.currentTimeMillis() - ar8Var.K > 500) {
                            ar8Var.K = System.currentTimeMillis();
                            lkc lkcVar3 = ar8Var.E;
                            zcb zcbVar3 = ar8Var.d;
                            S2 = zcbVar3.E * ((float) zcbVar3.C);
                            lkcVar3.p0(S2, false);
                        }
                    }
                    ar8Var.G.setProgress(S2);
                    if (ar8Var.E.c0()) {
                        gl.r(zq8Var2);
                        gl.e3(zq8Var2, 1000.0f / gl.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                zq8 zq8Var3 = ar8Var.N;
                if (ar8Var.y != null && ar8Var.e == null && !ar8Var.i() && ar8Var.G != null) {
                    long S3 = ar8Var.y.S();
                    zcb zcbVar4 = ar8Var.d;
                    if (zcbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = zcbVar4.s0;
                        float f6 = (float) zcbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > zcbVar4.t0 * f6) && System.currentTimeMillis() - ar8Var.K > 500) {
                            ar8Var.K = System.currentTimeMillis();
                            lkc lkcVar4 = ar8Var.y;
                            zcb zcbVar5 = ar8Var.d;
                            S3 = zcbVar5.s0 * ((float) zcbVar5.q0);
                            lkcVar4.p0(S3, false);
                            ar8Var.w(true);
                        }
                    }
                    ar8Var.G.setProgress(S3);
                    if (ar8Var.y.c0()) {
                        gl.r(zq8Var3);
                        gl.e3(zq8Var3, 1000.0f / gl.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                ljc ljcVar = ar8Var.n;
                if (ljcVar != null) {
                    qh4 qh4Var = ljcVar.b;
                    if (qh4Var != null) {
                        qh4Var.postRunnable(new oh4(qh4Var, (byte) 0));
                    }
                    ljcVar.a = null;
                    ar8Var.removeView(ar8Var.n);
                    ar8Var.n = null;
                    return;
                }
                return;
        }
    }
}
