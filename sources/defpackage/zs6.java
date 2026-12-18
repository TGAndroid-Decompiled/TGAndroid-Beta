package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class zs6 implements Runnable {
    public final byte a;
    public final dt6 b;

    public zs6(dt6 dt6Var, byte b) {
        this.a = b;
        this.b = dt6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        dt6 dt6Var = this.b;
        switch (b) {
            case 0:
                dt6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                ut6 ut6Var = dt6Var.w;
                i = ((e) ut6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                ut6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                ut6 ut6Var2 = dt6Var.w;
                ut6Var2.S1(0, true, null, true);
                ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                return;
            case 3:
                ut6 ut6Var3 = dt6Var.w;
                ut6Var3.S1(0, true, null, true);
                ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                return;
            default:
                dt6Var.b.setLoading(false);
                return;
        }
    }
}
