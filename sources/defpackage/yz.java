package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
public final class yz implements ve, bl6, nsd, osd, k95, io0 {
    public final byte a;

    public yz(byte b) {
        this.a = b;
    }

    public static AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static void b(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override
    public final void c(ake akeVar) {
        rmf.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", akeVar);
    }

    @Override
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override
    public final int e(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final int f(krd krdVar, boolean z) {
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
        switch (this.a) {
            case 13:
                if (il6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int u0 = ord.u0(ord.X5, krdVar);
                if (z) {
                    return ord.q1(0.9f, -15658735);
                }
                return r1g.n(f, u0, -14145496);
            case 14:
                il6.e(262144);
                return 0;
            case 15:
                if (il6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return ord.q1(f2, ord.u0(ord.X5, krdVar));
            case 16:
                if (!il6.e(256)) {
                    return ord.v0(null, ord.A8, false);
                }
                int v0 = ord.v0(null, ord.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return ord.q1(f3, v0);
            case 17:
                if (il6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return r1g.n(f4, ord.u0(ord.X5, krdVar), ord.u0(ord.De, krdVar));
            case 18:
                if (il6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return r1g.n(f5, ord.u0(ord.X5, krdVar), ord.u0(ord.Il, krdVar));
            case 19:
                if (il6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return r1g.n(f6, ord.u0(ord.X5, krdVar), ord.u0(ord.Il, krdVar));
            case 20:
                return 855638016;
            case 21:
                return 1073741824;
            case 22:
                return ord.q1(0.88f, ord.u0(ord.X5, krdVar));
            case 23:
                int u02 = ord.u0(ord.b5, krdVar);
                if (z) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.78f;
                }
                return ord.q1(f7, u02);
            case 24:
                return ord.q1(0.075f, -16777216);
            case 25:
                if (il6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return ord.q1(f8, ord.u0(ord.oj, krdVar));
            case 26:
                int u03 = ord.u0(ord.A8, krdVar);
                if (z) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.825f;
                }
                return ord.q1(f9, u03);
            case 27:
                if (il6.e(262144)) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.76f;
                }
                return r1g.n(f10, ord.u0(ord.X5, krdVar), ord.u0(ord.Hl, krdVar));
            case 28:
                if (il6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return ord.q1(f11, ord.u0(ord.X5, krdVar));
            default:
                return ord.q1(0.78f, ord.u0(ord.b5, krdVar));
        }
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        m60 m60Var;
        switch (this.a) {
            case 4:
                mf3 mf3Var = (mf3) obj;
                of3 of3Var = mf3Var.a;
                if (mf3Var == of3Var.j && of3Var.n != null) {
                    vl2 vl2Var = of3Var.p;
                    int i = vl2Var.b;
                    if (i != -1) {
                        long j2 = ((i30) vl2Var.e).f / i;
                        c70 c70Var = of3Var.t;
                        c70Var.getClass();
                        j = ghe.e0(c70Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    of3Var.n.M0(ghe.n0(j), ((i30) of3Var.p.e).f, SystemClock.elapsedRealtime() - of3Var.Z);
                    return;
                }
                return;
            case 5:
                m60 m60Var2 = ((mf3) obj).a.n;
                if (m60Var2 != 0) {
                    m60Var2.r0(new Object());
                    return;
                }
                return;
            case 6:
                mf3 mf3Var2 = (mf3) obj;
                of3 of3Var2 = mf3Var2.a;
                if (mf3Var2 == of3Var2.j && (m60Var = of3Var2.n) != null && of3Var2.R) {
                    m60Var.I0();
                    return;
                }
                return;
            case 7:
                mf3 mf3Var3 = (mf3) obj;
                of3 of3Var3 = mf3Var3.a;
                if (mf3Var3 == of3Var3.j && of3Var3.P) {
                    of3Var3.Q = true;
                    return;
                }
                return;
            default:
                m60 m60Var3 = ((lf3) obj).a.n;
                if (m60Var3 != null) {
                    m60Var3.k0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 1:
                dfVar.dismiss();
                return;
            default:
                dfVar.dismiss();
                return;
        }
    }
}
