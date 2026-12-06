package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class z48 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public z48(PasscodeActivity passcodeActivity, boolean z, byte b) {
        this.a = b;
        this.b = passcodeActivity;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.getMediaDataController().o();
                if (z) {
                    passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                    ka6 ka6Var = passcodeActivity.V;
                    if (ka6Var != null) {
                        ul.e3(ka6Var);
                        passcodeActivity.V = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                yt7.e().k(53, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                ul.r(passcodeActivity.U);
                return;
        }
    }
}
