package defpackage;

import org.telegram.ui.Dictation.DictationAsr;
public final class wsc implements vhc {
    public final byte a;
    public final btc b;
    public final String[] c;

    public wsc(btc btcVar, String[] strArr, byte b) {
        this.a = b;
        this.b = btcVar;
        this.c = strArr;
    }

    @Override
    public final void a(Object obj) {
        ip3 ip3Var;
        boolean z;
        ip3 ip3Var2;
        etc etcVar;
        byte b = this.a;
        boolean z2 = true;
        String[] strArr = this.c;
        btc btcVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                if (num.intValue() == 0) {
                    DictationAsr.d0(true);
                    return;
                }
                String str = strArr[num.intValue() - 1];
                sn3 N = DictationAsr.N(str);
                if (N == null || DictationAsr.z(N)) {
                    z2 = false;
                }
                DictationAsr.c0(str);
                DictationAsr.t(N);
                if (z2 && btcVar.c == 2 && btcVar.Y == null && btcVar.g0 == null) {
                    btcVar.N.clear();
                    btcVar.q();
                }
                String L = ho3.L(str);
                btcVar.n0 = L;
                tsc tscVar = btcVar.L;
                if (tscVar != null) {
                    tscVar.setLanguage(L);
                }
                if (btcVar.c == 2 && (ip3Var = btcVar.f) != null) {
                    ip3Var.j(str);
                }
                btcVar.v();
                return;
            default:
                btcVar.getClass();
                if (num.intValue() == 0) {
                    DictationAsr.d0(true);
                    return;
                }
                String str2 = strArr[num.intValue() - 1];
                sn3 N2 = DictationAsr.N(str2);
                if (N2 != null && !DictationAsr.z(N2)) {
                    z = true;
                } else {
                    z = false;
                }
                DictationAsr.c0(str2);
                DictationAsr.t(N2);
                if (z && btcVar.c == 2 && (etcVar = btcVar.h) != null) {
                    btcVar.n = "";
                    if (etcVar.Q1) {
                        etcVar.y1 = null;
                    }
                    etcVar.l0 = "";
                    etcVar.z1 = -1;
                    etcVar.m0 = null;
                    etcVar.p0.clear();
                    etcVar.V0 = true;
                    etcVar.E0 = 0.0f;
                    etcVar.D0 = 0.0f;
                    etcVar.F0 = 0.0f;
                    etcVar.G0 = 0.0f;
                    etcVar.I0 = -1.0f;
                    etcVar.H0 = -1.0f;
                    etcVar.K0 = -1.0f;
                    etcVar.M0 = false;
                    etcVar.T0 = 0L;
                    etcVar.U0 = 0.0f;
                    etcVar.B0 = true;
                    etcVar.a1 = true;
                    etcVar.invalidate();
                }
                etc etcVar2 = btcVar.h;
                if (etcVar2 != null) {
                    etcVar2.setLanguage(ho3.L(str2));
                }
                if (btcVar.c == 2 && (ip3Var2 = btcVar.f) != null) {
                    ip3Var2.j(str2);
                }
                btcVar.v();
                return;
        }
    }
}
