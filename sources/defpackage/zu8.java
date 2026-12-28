package defpackage;
public final class zu8 implements Runnable {
    public final byte a;
    public final av8 b;

    public zu8(av8 av8Var, byte b) {
        this.a = b;
        this.b = av8Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        av8 av8Var = this.b;
        switch (b) {
            case 0:
                av8Var.r();
                return;
            case 1:
                av8Var.m(0L);
                return;
            case 2:
                zu8 zu8Var = av8Var.O;
                ccf ccfVar = av8Var.e;
                if (ccfVar != null && av8Var.J != null) {
                    long S = ccfVar.S();
                    if (av8Var.getDuration() > 1) {
                        float duration = ((float) S) / ((float) av8Var.getDuration());
                        if (!av8Var.J.s1) {
                            kgb kgbVar = av8Var.d;
                            if ((duration < kgbVar.Z || duration > kgbVar.a0) && System.currentTimeMillis() - av8Var.N > 500) {
                                av8Var.N = System.currentTimeMillis();
                                ccf ccfVar2 = av8Var.e;
                                S = av8Var.d.Z * ((float) av8Var.getDuration());
                                ccfVar2.p0(S, false);
                                av8Var.w(true);
                                av8Var.y(true);
                                av8Var.J.setProgress(av8Var.e.S());
                            }
                        }
                        if (S < av8Var.M) {
                            z = true;
                        } else {
                            z = false;
                        }
                        av8Var.w(z);
                        if (S >= av8Var.M) {
                            z2 = false;
                        }
                        av8Var.y(z2);
                        av8Var.J.setProgress(av8Var.e.S());
                    } else {
                        av8Var.J.setProgress(av8Var.e.S());
                    }
                    if (av8Var.e.c0()) {
                        nm.r(zu8Var);
                        nm.i3(zu8Var, 1000.0f / nm.r);
                    }
                    av8Var.M = S;
                    return;
                }
                return;
            case 3:
                zu8 zu8Var2 = av8Var.P;
                if (av8Var.H != null && av8Var.e == null && av8Var.y == null && av8Var.J != null && !av8Var.i()) {
                    long S2 = av8Var.H.S();
                    kgb kgbVar2 = av8Var.d;
                    if (kgbVar2 != null) {
                        float f = (float) S2;
                        float f2 = kgbVar2.E;
                        float f3 = (float) kgbVar2.C;
                        if ((f < f2 * f3 || f > kgbVar2.F * f3) && System.currentTimeMillis() - av8Var.N > 500) {
                            av8Var.N = System.currentTimeMillis();
                            ccf ccfVar3 = av8Var.H;
                            kgb kgbVar3 = av8Var.d;
                            S2 = kgbVar3.E * ((float) kgbVar3.C);
                            ccfVar3.p0(S2, false);
                        }
                    }
                    av8Var.J.setProgress(S2);
                    if (av8Var.H.c0()) {
                        nm.r(zu8Var2);
                        nm.i3(zu8Var2, 1000.0f / nm.r);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                zu8 zu8Var3 = av8Var.Q;
                if (av8Var.y != null && av8Var.e == null && !av8Var.i() && av8Var.J != null) {
                    long S3 = av8Var.y.S();
                    kgb kgbVar4 = av8Var.d;
                    if (kgbVar4 != null) {
                        float f4 = (float) S3;
                        float f5 = kgbVar4.s0;
                        float f6 = (float) kgbVar4.q0;
                        if ((f4 < f5 * f6 || f4 > kgbVar4.t0 * f6) && System.currentTimeMillis() - av8Var.N > 500) {
                            av8Var.N = System.currentTimeMillis();
                            ccf ccfVar4 = av8Var.y;
                            kgb kgbVar5 = av8Var.d;
                            S3 = kgbVar5.s0 * ((float) kgbVar5.q0);
                            ccfVar4.p0(S3, false);
                            av8Var.w(true);
                        }
                    }
                    av8Var.J.setProgress(S3);
                    if (av8Var.y.c0()) {
                        nm.r(zu8Var3);
                        nm.i3(zu8Var3, 1000.0f / nm.r);
                        return;
                    }
                    return;
                }
                return;
            default:
                z9f z9fVar = av8Var.n;
                if (z9fVar != null) {
                    lk4 lk4Var = z9fVar.b;
                    if (lk4Var != null) {
                        lk4Var.postRunnable(new jk4(lk4Var, (byte) 0));
                    }
                    z9fVar.a = null;
                    av8Var.removeView(av8Var.n);
                    av8Var.n = null;
                    return;
                }
                return;
        }
    }
}
