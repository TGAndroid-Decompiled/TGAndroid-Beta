package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class w65 implements ud {
    public final byte a;
    public final TwoStepVerificationActivity b;

    public w65(TwoStepVerificationActivity twoStepVerificationActivity, byte b) {
        this.a = b;
        this.b = twoStepVerificationActivity;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
        switch (b) {
            case 0:
                twoStepVerificationActivity.presentFragment(new tfc(6, null));
                return;
            case 1:
                twoStepVerificationActivity.finishFragment();
                return;
            case 2:
                twoStepVerificationActivity.getConnectionsManager().sendRequest(new TL_account.declinePasswordReset(), new ffc(twoStepVerificationActivity, (byte) 0));
                return;
            case 3:
                twoStepVerificationActivity.e0();
                return;
            case 4:
                twoStepVerificationActivity.A0();
                return;
            default:
                twoStepVerificationActivity.A0();
                return;
        }
    }
}
