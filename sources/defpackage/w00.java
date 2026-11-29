package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class w00 implements z96, fe, xrb, yrb, nm0, js7 {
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
    public final int e(wqb wqbVar, boolean z) {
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
                if (ga6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int v0 = brb.v0(brb.d6, wqbVar);
                if (z) {
                    return brb.p1(0.9f, -15658735);
                }
                return swd.m(f, v0, -14145496);
            case 11:
                if (ga6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return brb.p1(f2, brb.v0(brb.d6, wqbVar));
            case 12:
                if (!ga6.e(256)) {
                    return brb.w0(null, brb.G8, false);
                }
                int w0 = brb.w0(null, brb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return brb.p1(f3, w0);
            case 13:
                if (ga6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return swd.m(f4, brb.v0(brb.d6, wqbVar), brb.v0(brb.Je, wqbVar));
            case 14:
                if (ga6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return swd.m(f5, brb.v0(brb.a7, wqbVar), brb.v0(brb.d6, wqbVar));
            case 15:
                if (ga6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return swd.m(f6, brb.v0(brb.d6, wqbVar), brb.v0(brb.Ql, wqbVar));
            case 16:
                if (ga6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return swd.m(f7, brb.v0(brb.d6, wqbVar), brb.v0(brb.Ql, wqbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return brb.p1(0.88f, brb.v0(brb.d6, wqbVar));
            case 20:
                if (ga6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return brb.p1(f8, brb.v0(brb.wj, wqbVar));
            case 21:
                int v02 = brb.v0(brb.h5, wqbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return brb.p1(f9, v02);
            case 22:
                return brb.p1(0.075f, -16777216);
            case 23:
                int v03 = brb.v0(brb.G8, wqbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return brb.p1(f10, v03);
            case 24:
                if (ga6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return swd.m(f11, brb.v0(brb.d6, wqbVar), brb.v0(brb.Pl, wqbVar));
            case 25:
                if (ga6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return brb.p1(f12, brb.v0(brb.d6, wqbVar));
            case 26:
                return brb.p1(0.78f, brb.v0(brb.h5, wqbVar));
            case 27:
                return brb.p1(0.7f, brb.v0(brb.d6, wqbVar));
            default:
                ga6.e(262144);
                return 0;
        }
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
        u40 u40Var;
        switch (this.a) {
            case 2:
                pb3 pb3Var = (pb3) obj;
                rb3 rb3Var = pb3Var.a;
                if (pb3Var == rb3Var.j && rb3Var.n != null) {
                    vi2 vi2Var = rb3Var.p;
                    int i = vi2Var.b;
                    if (i != -1) {
                        long j2 = ((r10) vi2Var.e).f / i;
                        k50 k50Var = rb3Var.t;
                        k50Var.getClass();
                        j = ifc.Z(k50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    rb3Var.n.A0(ifc.i0(j), ((r10) rb3Var.p.e).f, SystemClock.elapsedRealtime() - rb3Var.Z);
                    return;
                }
                return;
            case 3:
                u40 u40Var2 = ((pb3) obj).a.n;
                if (u40Var2 != null) {
                    u40Var2.u(new jh5((byte) 14));
                    return;
                }
                return;
            case 4:
                pb3 pb3Var2 = (pb3) obj;
                rb3 rb3Var2 = pb3Var2.a;
                if (pb3Var2 == rb3Var2.j && (u40Var = rb3Var2.n) != null && rb3Var2.R) {
                    u40Var.s0();
                    return;
                }
                return;
            case 5:
                pb3 pb3Var3 = (pb3) obj;
                rb3 rb3Var3 = pb3Var3.a;
                if (pb3Var3 == rb3Var3.j && rb3Var3.P) {
                    rb3Var3.Q = true;
                    return;
                }
                return;
            default:
                u40 u40Var3 = ((ob3) obj).a.n;
                if (u40Var3 != null) {
                    u40Var3.Y();
                    return;
                }
                return;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        ieVar.dismiss();
    }
}
