package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class w00 implements kc6, nd, gwb, hwb, lm0, lw7 {
    public final byte a;

    public w00(byte b) {
        this.a = b;
    }

    public static AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override
    public final void e(int i, View view) {
        ((b8) view).d(i, i);
    }

    @Override
    public final int f(View view) {
        b8 b8Var = (b8) view;
        if (b8Var.getTextView() != null) {
            return b8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        s40 s40Var;
        switch (this.a) {
            case 2:
                gc3 gc3Var = (gc3) obj;
                ic3 ic3Var = gc3Var.a;
                if (gc3Var == ic3Var.j && ic3Var.n != null) {
                    dj2 dj2Var = ic3Var.p;
                    int i = dj2Var.b;
                    if (i != -1) {
                        long j2 = ((q10) dj2Var.e).f / i;
                        i50 i50Var = ic3Var.t;
                        i50Var.getClass();
                        j = wjc.Z(i50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ic3Var.n.z0(wjc.i0(j), ((q10) ic3Var.p.e).f, SystemClock.elapsedRealtime() - ic3Var.Z);
                    return;
                }
                return;
            case 3:
                s40 s40Var2 = ((gc3) obj).a.n;
                if (s40Var2 != null) {
                    s40Var2.r(new tj5((byte) 14));
                    return;
                }
                return;
            case 4:
                gc3 gc3Var2 = (gc3) obj;
                ic3 ic3Var2 = gc3Var2.a;
                if (gc3Var2 == ic3Var2.j && (s40Var = ic3Var2.n) != null && ic3Var2.R) {
                    s40Var.t0();
                    return;
                }
                return;
            case 5:
                gc3 gc3Var3 = (gc3) obj;
                ic3 ic3Var3 = gc3Var3.a;
                if (gc3Var3 == ic3Var3.j && ic3Var3.P) {
                    ic3Var3.Q = true;
                    return;
                }
                return;
            default:
                s40 s40Var3 = ((fc3) obj).a.n;
                if (s40Var3 != null) {
                    s40Var3.W();
                    return;
                }
                return;
        }
    }

    @Override
    public final int k(hvb hvbVar, boolean z) {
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
                if (rc6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int v0 = lvb.v0(lvb.d6, hvbVar);
                if (z) {
                    return lvb.p1(0.9f, -15658735);
                }
                return x1e.m(f, v0, -14145496);
            case 11:
                if (rc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return lvb.p1(f2, lvb.v0(lvb.d6, hvbVar));
            case 12:
                if (!rc6.e(256)) {
                    return lvb.w0(null, lvb.G8, false);
                }
                int w0 = lvb.w0(null, lvb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return lvb.p1(f3, w0);
            case 13:
                if (rc6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return x1e.m(f4, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Je, hvbVar));
            case 14:
                if (rc6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return x1e.m(f5, lvb.v0(lvb.a7, hvbVar), lvb.v0(lvb.d6, hvbVar));
            case 15:
                if (rc6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return x1e.m(f6, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Ql, hvbVar));
            case 16:
                if (rc6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return x1e.m(f7, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Ql, hvbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return lvb.p1(0.88f, lvb.v0(lvb.d6, hvbVar));
            case 20:
                if (rc6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return lvb.p1(f8, lvb.v0(lvb.wj, hvbVar));
            case 21:
                int v02 = lvb.v0(lvb.h5, hvbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return lvb.p1(f9, v02);
            case 22:
                return lvb.p1(0.075f, -16777216);
            case 23:
                int v03 = lvb.v0(lvb.G8, hvbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return lvb.p1(f10, v03);
            case 24:
                if (rc6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return x1e.m(f11, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Pl, hvbVar));
            case 25:
                if (rc6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return lvb.p1(f12, lvb.v0(lvb.d6, hvbVar));
            case 26:
                return lvb.p1(0.78f, lvb.v0(lvb.h5, hvbVar));
            case 27:
                return lvb.p1(0.7f, lvb.v0(lvb.d6, hvbVar));
            default:
                rc6.e(262144);
                return 0;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        qdVar.dismiss();
    }
}
