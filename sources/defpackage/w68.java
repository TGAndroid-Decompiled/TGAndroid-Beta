package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class w68 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public w68(PasscodeActivity passcodeActivity, byte b) {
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
                pi4 pi4Var = passcodeActivity.W;
                if (pi4Var != null) {
                    bm.f3(pi4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                lc6 lc6Var = passcodeActivity.V;
                if (lc6Var != null) {
                    bm.f3(lc6Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                w68 w68Var = new w68(passcodeActivity, (byte) 4);
                if (passcodeActivity.r0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                bm.g3(w68Var, j);
                return;
            case 4:
                if (passcodeActivity.r0()) {
                    for (zm2 zm2Var : passcodeActivity.n.f) {
                        zm2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                bm.U3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.y0();
                return;
        }
    }
}
