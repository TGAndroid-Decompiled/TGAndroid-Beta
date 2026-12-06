package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class y48 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public y48(PasscodeActivity passcodeActivity, byte b) {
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
                passcodeActivity.n.postDelayed(passcodeActivity.T, 3000L);
                passcodeActivity.S = true;
                return;
            case 1:
                zh4 zh4Var = passcodeActivity.W;
                if (zh4Var != null) {
                    ul.e3(zh4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                ka6 ka6Var = passcodeActivity.V;
                if (ka6Var != null) {
                    ul.e3(ka6Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                y48 y48Var = new y48(passcodeActivity, (byte) 4);
                if (passcodeActivity.q0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                ul.f3(y48Var, j);
                return;
            case 4:
                if (passcodeActivity.q0()) {
                    for (jm2 jm2Var : passcodeActivity.n.f) {
                        jm2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                ul.T3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.x0();
                return;
        }
    }
}
