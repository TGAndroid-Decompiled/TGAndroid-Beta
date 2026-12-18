package defpackage;

import org.telegram.ui.PrivacyControlActivity;
public final class w29 implements wd {
    public final byte a;
    public final PrivacyControlActivity b;

    public w29(PrivacyControlActivity privacyControlActivity, byte b) {
        this.a = b;
        this.b = privacyControlActivity;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        PrivacyControlActivity privacyControlActivity = this.b;
        switch (b) {
            case 0:
                privacyControlActivity.R0();
                return;
            case 1:
                privacyControlActivity.finishFragment();
                return;
            default:
                privacyControlActivity.finishFragment();
                return;
        }
    }
}
