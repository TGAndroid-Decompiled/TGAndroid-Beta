package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class yv0 implements qqa {
    public final byte a;
    public final Object b;

    public yv0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void K(int i, boolean z) {
        pj6 pj6Var;
        r18 r18Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ow0 ow0Var = ((xw0) obj).x;
                if (i > hl.M(20.0f)) {
                    ow0Var.d(ow0Var.getTopActionBarOffsetY() + (-ow0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                ak6 ak6Var = (ak6) obj;
                if (i > hl.M(20.0f) && ak6Var.r1()) {
                    hl.u1(ak6Var.fragmentView);
                }
                if (i <= hl.M(20.0f) && (pj6Var = ak6Var.U) != null) {
                    pj6Var.run();
                    ak6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= hl.M(20.0f) && (r18Var = passcodeActivity.U) != null) {
                    r18Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                gzc gzcVar = (gzc) obj;
                if (i <= hl.M(20.0f)) {
                    i = 0;
                }
                gzcVar.n = i;
                gzcVar.onInsets(gzcVar.r, gzcVar.s, gzcVar.w, gzcVar.x);
                return;
        }
    }
}
