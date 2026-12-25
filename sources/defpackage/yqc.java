package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.TwoStepVerificationActivity;
public final class yqc extends lrc {
    public final TwoStepVerificationActivity k0;

    public yqc(TwoStepVerificationActivity twoStepVerificationActivity, int i, TL_account.Password password) {
        super(i, 4, password);
        this.k0 = twoStepVerificationActivity;
    }

    @Override
    public final void J0() {
        this.k0.M = true;
    }
}
