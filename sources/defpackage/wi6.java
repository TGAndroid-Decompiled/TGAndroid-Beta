package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class wi6 implements Runnable {
    public final byte a;
    public final bj6 b;

    public wi6(bj6 bj6Var, byte b) {
        this.a = b;
        this.b = bj6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        bj6 bj6Var = this.b;
        switch (b) {
            case 0:
                bj6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                rj6 rj6Var = bj6Var.w;
                i = ((e) rj6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                rj6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                rj6 rj6Var2 = bj6Var.w;
                rj6Var2.J1(0, true, null, true);
                rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                return;
            case 3:
                rj6 rj6Var3 = bj6Var.w;
                rj6Var3.J1(0, true, null, true);
                rj6Var3.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                return;
            default:
                bj6Var.b.setLoading(false);
                return;
        }
    }
}
