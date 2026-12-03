package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class xk6 implements Runnable {
    public final byte a;
    public final bl6 b;

    public xk6(bl6 bl6Var, byte b) {
        this.a = b;
        this.b = bl6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        bl6 bl6Var = this.b;
        switch (b) {
            case 0:
                bl6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                tl6 tl6Var = bl6Var.w;
                i = ((e) tl6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                tl6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                tl6 tl6Var2 = bl6Var.w;
                tl6Var2.J1(0, true, null, true);
                tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, null));
                return;
            case 3:
                tl6 tl6Var3 = bl6Var.w;
                tl6Var3.J1(0, true, null, true);
                tl6Var3.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, null));
                return;
            default:
                bl6Var.b.setLoading(false);
                return;
        }
    }
}
