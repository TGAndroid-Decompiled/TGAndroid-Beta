package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class y88 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public y88(PasscodeActivity passcodeActivity, byte b) {
        this.a = b;
        this.b = passcodeActivity;
    }

    @Override
    public final void run() {
        long j;
        byte b = this.a;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.n.postDelayed(passcodeActivity.W, 3000L);
                passcodeActivity.V = true;
                return;
            case 1:
                nj4 nj4Var = passcodeActivity.Z;
                if (nj4Var != null) {
                    nm.h3(nj4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                xc6 xc6Var = passcodeActivity.Y;
                if (xc6Var != null) {
                    nm.h3(xc6Var);
                    passcodeActivity.Y = null;
                    return;
                }
                return;
            case 3:
                y88 y88Var = new y88(passcodeActivity, (byte) 4);
                if (passcodeActivity.y0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                nm.i3(y88Var, j);
                return;
            case 4:
                if (passcodeActivity.y0()) {
                    for (im2 im2Var : passcodeActivity.n.f) {
                        im2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.V = false;
                nm.W3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.F0();
                return;
        }
    }
}
