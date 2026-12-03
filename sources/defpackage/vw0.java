package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class vw0 implements nsa {
    public final byte a;
    public final Object b;

    public vw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void M(int i, boolean z) {
        fl6 fl6Var;
        k38 k38Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                lx0 lx0Var = ((ux0) obj).x;
                if (i > ol.M(20.0f)) {
                    lx0Var.d(lx0Var.getTopActionBarOffsetY() + (-lx0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                rl6 rl6Var = (rl6) obj;
                if (i > ol.M(20.0f) && rl6Var.s1()) {
                    ol.u1(rl6Var.fragmentView);
                }
                if (i <= ol.M(20.0f) && (fl6Var = rl6Var.U) != null) {
                    fl6Var.run();
                    rl6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= ol.M(20.0f) && (k38Var = passcodeActivity.U) != null) {
                    k38Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                e1d e1dVar = (e1d) obj;
                if (i <= ol.M(20.0f)) {
                    i = 0;
                }
                e1dVar.n = i;
                e1dVar.onInsets(e1dVar.r, e1dVar.s, e1dVar.w, e1dVar.x);
                return;
        }
    }
}
