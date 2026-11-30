package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xac extends nbc {
    public final TwoStepVerificationActivity l0;

    public xac(TwoStepVerificationActivity twoStepVerificationActivity, int i, TL_account.Password password) {
        super(i, 4, password);
        this.l0 = twoStepVerificationActivity;
    }

    @Override
    public final void F0() {
        this.l0.O = true;
    }
}
