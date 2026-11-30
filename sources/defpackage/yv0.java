package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class yv0 implements ipa {
    public final byte a;
    public final Object b;

    public yv0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void K(int i, boolean z) {
        ki6 ki6Var;
        k08 k08Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ow0 ow0Var = ((xw0) obj).x;
                if (i > gl.M(20.0f)) {
                    ow0Var.d(ow0Var.getTopActionBarOffsetY() + (-ow0Var.getOffsetY()));
                    return;
                }
                return;
            case 1:
                vi6 vi6Var = (vi6) obj;
                if (i > gl.M(20.0f) && vi6Var.r1()) {
                    gl.u1(vi6Var.fragmentView);
                }
                if (i <= gl.M(20.0f) && (ki6Var = vi6Var.U) != null) {
                    ki6Var.run();
                    vi6Var.U = null;
                    return;
                }
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= gl.M(20.0f) && (k08Var = passcodeActivity.U) != null) {
                    k08Var.run();
                    passcodeActivity.U = null;
                    return;
                }
                return;
            default:
                oxc oxcVar = (oxc) obj;
                if (i <= gl.M(20.0f)) {
                    i = 0;
                }
                oxcVar.n = i;
                oxcVar.onInsets(oxcVar.r, oxcVar.s, oxcVar.w, oxcVar.x);
                return;
        }
    }
}
