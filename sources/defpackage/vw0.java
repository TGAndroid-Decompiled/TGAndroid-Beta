package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class vw0 implements osa {
    public final byte a;
    public final Object b;

    public vw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void M(int i, boolean z) {
        gl6 gl6Var;
        l38 l38Var;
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
                sl6 sl6Var = (sl6) obj;
                if (i > ol.M(20.0f) && sl6Var.s1()) {
                    ol.u1(sl6Var.fragmentView);
                }
                if (i <= ol.M(20.0f) && (gl6Var = sl6Var.U) != null) {
                    gl6Var.run();
                    sl6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= ol.M(20.0f) && (l38Var = passcodeActivity.U) != null) {
                    l38Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                f1d f1dVar = (f1d) obj;
                if (i <= ol.M(20.0f)) {
                    i = 0;
                }
                f1dVar.n = i;
                f1dVar.onInsets(f1dVar.r, f1dVar.s, f1dVar.w, f1dVar.x);
                return;
        }
    }
}
