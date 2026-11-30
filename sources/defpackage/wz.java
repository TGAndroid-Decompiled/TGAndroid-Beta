package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class wz implements e96, ed, krb, lrb, nl0, yr7 {
    public final byte a;

    public wz(byte b) {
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
    public final void d(int i, View view) {
        ((a8) view).d(i, i);
    }

    @Override
    public final int f(View view) {
        a8 a8Var = (a8) view;
        if (a8Var.getTextView() != null) {
            return a8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        u30 u30Var;
        switch (this.a) {
            case 2:
                qa3 qa3Var = (qa3) obj;
                sa3 sa3Var = qa3Var.a;
                if (qa3Var == sa3Var.j && sa3Var.n != null) {
                    wh2 wh2Var = sa3Var.p;
                    int i = wh2Var.b;
                    if (i != -1) {
                        long j2 = ((r00) wh2Var.e).f / i;
                        k40 k40Var = sa3Var.t;
                        k40Var.getClass();
                        j = xec.Z(k40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    sa3Var.n.C0(xec.i0(j), ((r00) sa3Var.p.e).f, SystemClock.elapsedRealtime() - sa3Var.Z);
                    return;
                }
                return;
            case 3:
                u30 u30Var2 = ((qa3) obj).a.n;
                if (u30Var2 != null) {
                    u30Var2.u(new og5((byte) 14));
                    return;
                }
                return;
            case 4:
                qa3 qa3Var2 = (qa3) obj;
                sa3 sa3Var2 = qa3Var2.a;
                if (qa3Var2 == sa3Var2.j && (u30Var = sa3Var2.n) != null && sa3Var2.R) {
                    u30Var.w0();
                    return;
                }
                return;
            case 5:
                qa3 qa3Var3 = (qa3) obj;
                sa3 sa3Var3 = qa3Var3.a;
                if (qa3Var3 == sa3Var3.j && sa3Var3.P) {
                    sa3Var3.Q = true;
                    return;
                }
                return;
            default:
                u30 u30Var3 = ((pa3) obj).a.n;
                if (u30Var3 != null) {
                    u30Var3.Z();
                    return;
                }
                return;
        }
    }

    @Override
    public final int k(kqb kqbVar, boolean z) {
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
                if (l96.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int v0 = pqb.v0(pqb.d6, kqbVar);
                if (z) {
                    return pqb.p1(0.9f, -15658735);
                }
                return awd.m(f, v0, -14145496);
            case 11:
                if (l96.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return pqb.p1(f2, pqb.v0(pqb.d6, kqbVar));
            case 12:
                if (!l96.e(256)) {
                    return pqb.w0(null, pqb.G8, false);
                }
                int w0 = pqb.w0(null, pqb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return pqb.p1(f3, w0);
            case 13:
                if (l96.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return awd.m(f4, pqb.v0(pqb.d6, kqbVar), pqb.v0(pqb.Je, kqbVar));
            case 14:
                if (l96.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return awd.m(f5, pqb.v0(pqb.a7, kqbVar), pqb.v0(pqb.d6, kqbVar));
            case 15:
                if (l96.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return awd.m(f6, pqb.v0(pqb.d6, kqbVar), pqb.v0(pqb.Ql, kqbVar));
            case 16:
                if (l96.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return awd.m(f7, pqb.v0(pqb.d6, kqbVar), pqb.v0(pqb.Ql, kqbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return pqb.p1(0.88f, pqb.v0(pqb.d6, kqbVar));
            case 20:
                if (l96.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return pqb.p1(f8, pqb.v0(pqb.wj, kqbVar));
            case 21:
                int v02 = pqb.v0(pqb.h5, kqbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return pqb.p1(f9, v02);
            case 22:
                return pqb.p1(0.075f, -16777216);
            case 23:
                int v03 = pqb.v0(pqb.G8, kqbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return pqb.p1(f10, v03);
            case 24:
                if (l96.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return awd.m(f11, pqb.v0(pqb.d6, kqbVar), pqb.v0(pqb.Pl, kqbVar));
            case 25:
                if (l96.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return pqb.p1(f12, pqb.v0(pqb.d6, kqbVar));
            case 26:
                return pqb.p1(0.78f, pqb.v0(pqb.h5, kqbVar));
            case 27:
                return pqb.p1(0.7f, pqb.v0(pqb.d6, kqbVar));
            default:
                l96.e(262144);
                return 0;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        hdVar.dismiss();
    }
}
