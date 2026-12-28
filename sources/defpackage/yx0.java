package defpackage;

import android.animation.AnimatorSet;
public final class yx0 implements ew3 {
    public final byte a;
    public final Object b;

    public yx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cp) obj).e();
                return;
            case 1:
                n41 n41Var = (n41) obj;
                if (n41Var.d == xxaVar) {
                    n41Var.d = null;
                    return;
                }
                return;
            case 2:
                d31 d31Var = (d31) obj;
                if (!z) {
                    d31Var.run();
                    return;
                }
                return;
            case 3:
                bc1 bc1Var = (bc1) obj;
                xxa xxaVar2 = bc1Var.I;
                if (xxaVar2 != null) {
                    xxaVar2.d();
                    bc1Var.I = null;
                    return;
                }
                return;
            case 4:
                v22 v22Var = (v22) obj;
                if (v22Var.U3 == xxaVar && (animatorSet = v22Var.y) != null && !animatorSet.isRunning()) {
                    up1 up1Var = v22Var.W3;
                    v22Var.W3 = null;
                    if (up1Var != null) {
                        up1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                m52 m52Var = (m52) obj;
                m52Var.A0 = null;
                m52Var.B0 = 1.0f;
                m52Var.B0();
                return;
            case 6:
                pt7 pt7Var = (pt7) obj;
                if (pt7Var.e) {
                    f = pt7Var.b;
                }
                pt7Var.a = f;
                pt7Var.e = false;
                pt7Var.g.C1();
                return;
            case 7:
                kb8 kb8Var = (kb8) obj;
                if (xxaVar == kb8Var.c) {
                    kb8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((dl8) obj).E();
                return;
            case 9:
                dga dgaVar = (dga) obj;
                dgaVar.r = false;
                dgaVar.dismiss();
                return;
            case 10:
                fga fgaVar = (fga) obj;
                fgaVar.s = false;
                fgaVar.r = false;
                if (!z) {
                    xxaVar.d();
                }
                if (xxaVar == fgaVar.f) {
                    fgaVar.f = null;
                    return;
                }
                return;
            case 11:
                rma rmaVar = (rma) obj;
                rmaVar.y1.setVisibility(8);
                rmaVar.t2.setVisibility(8);
                pma pmaVar = rmaVar.F1;
                pmaVar.f = null;
                pmaVar.f();
                rmaVar.v2 = null;
                rmaVar.G2 = false;
                return;
            case 12:
                rma rmaVar2 = ((zla) obj).d;
                rmaVar2.z1.setVisibility(8);
                rmaVar2.A1.setVisibility(8);
                rmaVar2.s2.setVisibility(8);
                rmaVar2.v2 = null;
                return;
            case 13:
                ((uma) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((hpf) obj).f(z, f);
                return;
            default:
                nrf nrfVar = (nrf) obj;
                nrfVar.e0 = null;
                nrfVar.f0 = 1.0f;
                nrfVar.O0();
                return;
        }
    }
}
