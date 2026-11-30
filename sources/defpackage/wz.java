package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class wz implements ha6, fd, ssb, tsb, nl0, gt7 {
    public final byte a;

    public wz(byte b) {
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
        u30 u30Var;
        switch (this.a) {
            case 2:
                ta3 ta3Var = (ta3) obj;
                va3 va3Var = ta3Var.a;
                if (ta3Var == va3Var.j && va3Var.n != null) {
                    xh2 xh2Var = va3Var.p;
                    int i = xh2Var.b;
                    if (i != -1) {
                        long j2 = ((r00) xh2Var.e).f / i;
                        k40 k40Var = va3Var.t;
                        k40Var.getClass();
                        j = egc.Z(k40Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    va3Var.n.A0(egc.i0(j), ((r00) va3Var.p.e).f, SystemClock.elapsedRealtime() - va3Var.Z);
                    return;
                }
                return;
            case 3:
                u30 u30Var2 = ((ta3) obj).a.n;
                if (u30Var2 != null) {
                    u30Var2.u(new sh5((byte) 14));
                    return;
                }
                return;
            case 4:
                ta3 ta3Var2 = (ta3) obj;
                va3 va3Var2 = ta3Var2.a;
                if (ta3Var2 == va3Var2.j && (u30Var = va3Var2.n) != null && va3Var2.R) {
                    u30Var.s0();
                    return;
                }
                return;
            case 5:
                ta3 ta3Var3 = (ta3) obj;
                va3 va3Var3 = ta3Var3.a;
                if (ta3Var3 == va3Var3.j && va3Var3.P) {
                    va3Var3.Q = true;
                    return;
                }
                return;
            default:
                u30 u30Var3 = ((sa3) obj).a.n;
                if (u30Var3 != null) {
                    u30Var3.Y();
                    return;
                }
                return;
        }
    }

    @Override
    public final int k(trb trbVar, boolean z) {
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
                if (oa6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int v0 = xrb.v0(xrb.d6, trbVar);
                if (z) {
                    return xrb.p1(0.9f, -15658735);
                }
                return cyd.m(f, v0, -14145496);
            case 11:
                if (oa6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return xrb.p1(f2, xrb.v0(xrb.d6, trbVar));
            case 12:
                if (!oa6.e(256)) {
                    return xrb.w0(null, xrb.G8, false);
                }
                int w0 = xrb.w0(null, xrb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return xrb.p1(f3, w0);
            case 13:
                if (oa6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return cyd.m(f4, xrb.v0(xrb.d6, trbVar), xrb.v0(xrb.Je, trbVar));
            case 14:
                if (oa6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return cyd.m(f5, xrb.v0(xrb.a7, trbVar), xrb.v0(xrb.d6, trbVar));
            case 15:
                if (oa6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return cyd.m(f6, xrb.v0(xrb.d6, trbVar), xrb.v0(xrb.Ql, trbVar));
            case 16:
                if (oa6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return cyd.m(f7, xrb.v0(xrb.d6, trbVar), xrb.v0(xrb.Ql, trbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return xrb.p1(0.88f, xrb.v0(xrb.d6, trbVar));
            case 20:
                if (oa6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return xrb.p1(f8, xrb.v0(xrb.wj, trbVar));
            case 21:
                int v02 = xrb.v0(xrb.h5, trbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return xrb.p1(f9, v02);
            case 22:
                return xrb.p1(0.075f, -16777216);
            case 23:
                int v03 = xrb.v0(xrb.G8, trbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return xrb.p1(f10, v03);
            case 24:
                if (oa6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return cyd.m(f11, xrb.v0(xrb.d6, trbVar), xrb.v0(xrb.Pl, trbVar));
            case 25:
                if (oa6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return xrb.p1(f12, xrb.v0(xrb.d6, trbVar));
            case 26:
                return xrb.p1(0.78f, xrb.v0(xrb.h5, trbVar));
            case 27:
                return xrb.p1(0.7f, xrb.v0(xrb.d6, trbVar));
            default:
                oa6.e(262144);
                return 0;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        idVar.dismiss();
    }
}
