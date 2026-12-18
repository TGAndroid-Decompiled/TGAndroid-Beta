package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class xz implements wd, yj6, j7c, k7c, h85, mn0 {
    public final byte a;

    public xz(byte b) {
        this.a = b;
    }

    public static AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override
    public final void c(kyc kycVar) {
        v0e.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", kycVar);
    }

    @Override
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override
    public final int f(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        o50 o50Var;
        switch (this.a) {
            case 3:
                qe3 qe3Var = (qe3) obj;
                te3 te3Var = qe3Var.a;
                if (qe3Var == te3Var.j && te3Var.n != null) {
                    bl2 bl2Var = te3Var.p;
                    int i = bl2Var.b;
                    if (i != -1) {
                        long j2 = ((j20) bl2Var.e).f / i;
                        e60 e60Var = te3Var.t;
                        e60Var.getClass();
                        j = ovc.e0(e60Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    te3Var.n.x0(ovc.n0(j), ((j20) te3Var.p.e).f, SystemClock.elapsedRealtime() - te3Var.Z);
                    return;
                }
                return;
            case 4:
                o50 o50Var2 = ((qe3) obj).a.n;
                if (o50Var2 != 0) {
                    o50Var2.j0(new Object());
                    return;
                }
                return;
            case 5:
                qe3 qe3Var2 = (qe3) obj;
                te3 te3Var2 = qe3Var2.a;
                if (qe3Var2 == te3Var2.j && (o50Var = te3Var2.n) != null && te3Var2.R) {
                    o50Var.s0();
                    return;
                }
                return;
            case 6:
                qe3 qe3Var3 = (qe3) obj;
                te3 te3Var3 = qe3Var3.a;
                if (qe3Var3 == te3Var3.j && te3Var3.P) {
                    te3Var3.Q = true;
                    return;
                }
                return;
            default:
                o50 o50Var3 = ((pe3) obj).a.n;
                if (o50Var3 != null) {
                    o50Var3.a0();
                    return;
                }
                return;
        }
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        switch (this.a) {
            case 12:
                if (fk6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.8f;
                }
                return pfe.m(f, j6c.u0(j6c.U6, f6cVar), j6c.u0(j6c.X5, f6cVar));
            case 13:
                fk6.e(262144);
                return 0;
            case 14:
                if (fk6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return j6c.p1(f2, j6c.u0(j6c.X5, f6cVar));
            case 15:
                if (!fk6.e(256)) {
                    return j6c.v0(null, j6c.A8, false);
                }
                int v0 = j6c.v0(null, j6c.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return j6c.p1(f3, v0);
            case 16:
                if (fk6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return pfe.m(f4, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.De, f6cVar));
            case 17:
                if (fk6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return pfe.m(f5, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.Il, f6cVar));
            case 18:
                if (fk6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return pfe.m(f6, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.Il, f6cVar));
            case 19:
                return 855638016;
            case 20:
                return 1073741824;
            case 21:
                return j6c.p1(0.88f, j6c.u0(j6c.X5, f6cVar));
            case 22:
                if (fk6.e(262144)) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.76f;
                }
                int u0 = j6c.u0(j6c.X5, f6cVar);
                if (z) {
                    return j6c.p1(0.9f, -15658735);
                }
                return pfe.m(f7, u0, -14145496);
            case 23:
                int u02 = j6c.u0(j6c.b5, f6cVar);
                if (z) {
                    f8 = 0.82f;
                } else {
                    f8 = 0.78f;
                }
                return j6c.p1(f8, u02);
            case 24:
                return j6c.p1(0.075f, -16777216);
            case 25:
                if (fk6.e(262144)) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.76f;
                }
                return j6c.p1(f9, j6c.u0(j6c.oj, f6cVar));
            case 26:
                int u03 = j6c.u0(j6c.A8, f6cVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return j6c.p1(f10, u03);
            case 27:
                if (fk6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return pfe.m(f11, j6c.u0(j6c.X5, f6cVar), j6c.u0(j6c.Hl, f6cVar));
            case 28:
                if (fk6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return j6c.p1(f12, j6c.u0(j6c.X5, f6cVar));
            default:
                return j6c.p1(0.78f, j6c.u0(j6c.b5, f6cVar));
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 0:
                eeVar.dismiss();
                return;
            default:
                eeVar.dismiss();
                return;
        }
    }
}
