package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ww0 implements osa {
    public final byte a;
    public final Object b;

    public ww0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void M(int i, boolean z) {
        hl6 hl6Var;
        l38 l38Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mx0 mx0Var = ((vx0) obj).x;
                if (i > pl.M(20.0f)) {
                    mx0Var.d(mx0Var.getTopActionBarOffsetY() + (-mx0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                tl6 tl6Var = (tl6) obj;
                if (i > pl.M(20.0f) && tl6Var.s1()) {
                    pl.v1(tl6Var.fragmentView);
                }
                if (i <= pl.M(20.0f) && (hl6Var = tl6Var.U) != null) {
                    hl6Var.run();
                    tl6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= pl.M(20.0f) && (l38Var = passcodeActivity.U) != null) {
                    l38Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                f1d f1dVar = (f1d) obj;
                if (i <= pl.M(20.0f)) {
                    i = 0;
                }
                f1dVar.n = i;
                f1dVar.onInsets(f1dVar.r, f1dVar.s, f1dVar.w, f1dVar.x);
                return;
        }
    }
}
