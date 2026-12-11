package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class yvc implements xkc {
    public final byte a;
    public final dwc b;
    public final String[] c;

    public yvc(dwc dwcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = dwcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        lq3 lq3Var;
        boolean z;
        lq3 lq3Var2;
        gwc gwcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        dwc dwcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.n0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                uo3 V = DictationAsr.V(str);
                if (V == null || DictationAsr.B(V)) {
                    z2 = false;
                }
                DictationAsr.m0(str);
                DictationAsr.u(V, str);
                if (z2 && dwcVar.c == 2 && dwcVar.Y == null && dwcVar.g0 == null) {
                    dwcVar.N.clear();
                    dwcVar.p();
                }
                String L = kp3.L(str);
                dwcVar.n0 = L;
                uvc uvcVar = dwcVar.L;
                if (uvcVar != null) {
                    uvcVar.setLanguage(L);
                }
                if (dwcVar.c == 2 && (lq3Var = dwcVar.f) != null) {
                    lq3Var.l(str);
                }
                dwcVar.u();
                return;
            default:
                dwcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.n0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                uo3 V2 = DictationAsr.V(str2);
                if (V2 != null && !DictationAsr.B(V2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.m0(str2);
                DictationAsr.u(V2, str2);
                if (z && dwcVar.c == 2 && (gwcVar = dwcVar.h) != null) {
                    dwcVar.n = "";
                    if (gwcVar.S1) {
                        gwcVar.A1 = null;
                    }
                    gwcVar.n0 = "";
                    gwcVar.B1 = -1;
                    gwcVar.o0 = null;
                    gwcVar.r0.clear();
                    gwcVar.X0 = true;
                    gwcVar.G0 = 0.0f;
                    gwcVar.F0 = 0.0f;
                    gwcVar.H0 = 0.0f;
                    gwcVar.I0 = 0.0f;
                    gwcVar.K0 = -1.0f;
                    gwcVar.J0 = -1.0f;
                    gwcVar.M0 = -1.0f;
                    gwcVar.O0 = false;
                    gwcVar.V0 = 0L;
                    gwcVar.W0 = 0.0f;
                    gwcVar.D0 = true;
                    gwcVar.c1 = true;
                    gwcVar.invalidate();
                }
                gwc gwcVar2 = dwcVar.h;
                if (gwcVar2 != null) {
                    gwcVar2.setLanguage(kp3.L(str2));
                }
                if (dwcVar.c == 2 && (lq3Var2 = dwcVar.f) != null) {
                    lq3Var2.l(str2);
                }
                dwcVar.u();
                return;
        }
    }
}
