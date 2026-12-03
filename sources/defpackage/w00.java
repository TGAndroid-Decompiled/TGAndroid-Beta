package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class w00 implements ac6, nd, rub, sub, lm0, bv7 {
    public final byte a;

    public w00(byte b) {
        this.a = b;
    }

    public static AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override
    public final void a(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override
    public final int e(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        s40 s40Var;
        switch (this.a) {
            case 2:
                hc3 hc3Var = (hc3) obj;
                jc3 jc3Var = hc3Var.a;
                if (hc3Var == jc3Var.j && jc3Var.n != null) {
                    ej2 ej2Var = jc3Var.p;
                    int i = ej2Var.b;
                    if (i != -1) {
                        long j2 = ((q10) ej2Var.e).f / i;
                        i50 i50Var = jc3Var.t;
                        i50Var.getClass();
                        j = hic.Z(i50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    jc3Var.n.A0(hic.i0(j), ((q10) jc3Var.p.e).f, SystemClock.elapsedRealtime() - jc3Var.Z);
                    return;
                }
                return;
            case 3:
                s40 s40Var2 = ((hc3) obj).a.n;
                if (s40Var2 != null) {
                    s40Var2.s(new lj5((byte) 14));
                    return;
                }
                return;
            case 4:
                hc3 hc3Var2 = (hc3) obj;
                jc3 jc3Var2 = hc3Var2.a;
                if (hc3Var2 == jc3Var2.j && (s40Var = jc3Var2.n) != null && jc3Var2.R) {
                    s40Var.u0();
                    return;
                }
                return;
            case 5:
                hc3 hc3Var3 = (hc3) obj;
                jc3 jc3Var3 = hc3Var3.a;
                if (hc3Var3 == jc3Var3.j && jc3Var3.P) {
                    jc3Var3.Q = true;
                    return;
                }
                return;
            default:
                s40 s40Var3 = ((gc3) obj).a.n;
                if (s40Var3 != null) {
                    s40Var3.Y();
                    return;
                }
                return;
        }
    }

    @Override
    public final int l(stb stbVar, boolean z) {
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
            case 10:
                if (hc6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int v0 = wtb.v0(wtb.d6, stbVar);
                if (z) {
                    return wtb.p1(0.9f, -15658735);
                }
                return h0e.m(f, v0, -14145496);
            case 11:
                if (hc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return wtb.p1(f2, wtb.v0(wtb.d6, stbVar));
            case 12:
                if (!hc6.e(256)) {
                    return wtb.w0(null, wtb.G8, false);
                }
                int w0 = wtb.w0(null, wtb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return wtb.p1(f3, w0);
            case 13:
                if (hc6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return h0e.m(f4, wtb.v0(wtb.d6, stbVar), wtb.v0(wtb.Je, stbVar));
            case 14:
                if (hc6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return h0e.m(f5, wtb.v0(wtb.a7, stbVar), wtb.v0(wtb.d6, stbVar));
            case 15:
                if (hc6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return h0e.m(f6, wtb.v0(wtb.d6, stbVar), wtb.v0(wtb.Ql, stbVar));
            case 16:
                if (hc6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return h0e.m(f7, wtb.v0(wtb.d6, stbVar), wtb.v0(wtb.Ql, stbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return wtb.p1(0.88f, wtb.v0(wtb.d6, stbVar));
            case 20:
                if (hc6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return wtb.p1(f8, wtb.v0(wtb.wj, stbVar));
            case 21:
                int v02 = wtb.v0(wtb.h5, stbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return wtb.p1(f9, v02);
            case 22:
                return wtb.p1(0.075f, -16777216);
            case 23:
                int v03 = wtb.v0(wtb.G8, stbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return wtb.p1(f10, v03);
            case 24:
                if (hc6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return h0e.m(f11, wtb.v0(wtb.d6, stbVar), wtb.v0(wtb.Pl, stbVar));
            case 25:
                if (hc6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return wtb.p1(f12, wtb.v0(wtb.d6, stbVar));
            case 26:
                return wtb.p1(0.78f, wtb.v0(wtb.h5, stbVar));
            case 27:
                return wtb.p1(0.7f, wtb.v0(wtb.d6, stbVar));
            default:
                hc6.e(262144);
                return 0;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        qdVar.dismiss();
    }
}
