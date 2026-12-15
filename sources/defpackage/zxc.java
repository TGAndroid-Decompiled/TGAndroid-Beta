package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class zxc implements xmc {
    public final byte a;
    public final fyc b;
    public final String[] c;

    public zxc(fyc fycVar, String[] strArr, byte b) {
        this.a = b;
        this.b = fycVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        br3 br3Var;
        boolean z;
        br3 br3Var2;
        iyc iycVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        fyc fycVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.r0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                jp3 Y = DictationAsr.Y(str);
                if (Y == null || DictationAsr.C(Y)) {
                    z2 = false;
                }
                DictationAsr.q0(str);
                DictationAsr.v(Y, str);
                if (z2 && fycVar.c == 2 && fycVar.b0 == null && fycVar.j0 == null) {
                    fycVar.Q.clear();
                    fycVar.r();
                }
                String L = zp3.L(str);
                fycVar.q0 = L;
                vxc vxcVar = fycVar.O;
                if (vxcVar != null) {
                    vxcVar.setLanguage(L);
                }
                if (fycVar.c == 2 && (br3Var = fycVar.f) != null) {
                    br3Var.m(str);
                }
                fycVar.x();
                return;
            default:
                fycVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.r0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                jp3 Y2 = DictationAsr.Y(str2);
                if (Y2 != null && !DictationAsr.C(Y2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.q0(str2);
                DictationAsr.v(Y2, str2);
                if (z && fycVar.c == 2 && (iycVar = fycVar.h) != null) {
                    fycVar.n = "";
                    if (iycVar.S1) {
                        iycVar.A1 = null;
                    }
                    iycVar.n0 = "";
                    iycVar.B1 = -1;
                    iycVar.o0 = null;
                    iycVar.r0.clear();
                    iycVar.X0 = true;
                    iycVar.G0 = 0.0f;
                    iycVar.F0 = 0.0f;
                    iycVar.H0 = 0.0f;
                    iycVar.I0 = 0.0f;
                    iycVar.K0 = -1.0f;
                    iycVar.J0 = -1.0f;
                    iycVar.M0 = -1.0f;
                    iycVar.O0 = false;
                    iycVar.V0 = 0L;
                    iycVar.W0 = 0.0f;
                    iycVar.D0 = true;
                    iycVar.c1 = true;
                    iycVar.invalidate();
                }
                iyc iycVar2 = fycVar.h;
                if (iycVar2 != null) {
                    iycVar2.setLanguage(zp3.L(str2));
                }
                if (fycVar.c == 2 && (br3Var2 = fycVar.f) != null) {
                    br3Var2.m(str2);
                }
                fycVar.x();
                return;
        }
    }
}
