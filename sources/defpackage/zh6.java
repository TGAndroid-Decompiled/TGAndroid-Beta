package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class zh6 implements Runnable {
    public final byte a;
    public final ei6 b;

    public zh6(ei6 ei6Var, byte b) {
        this.a = b;
        this.b = ei6Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        ei6 ei6Var = this.b;
        switch (b) {
            case 0:
                ei6Var.o();
                return;
            case 1:
                PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, "sms");
                vi6 vi6Var = ei6Var.w;
                i = ((e) vi6Var).currentAccount;
                premiumPreviewFragment.setCurrentAccount(i);
                vi6Var.presentFragment(premiumPreviewFragment);
                return;
            case 2:
                vi6 vi6Var2 = ei6Var.w;
                vi6Var2.I1(0, true, null, true);
                vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                return;
            case 3:
                vi6 vi6Var3 = ei6Var.w;
                vi6Var3.I1(0, true, null, true);
                vi6Var3.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                return;
            default:
                ei6Var.b.setLoading(false);
                return;
        }
    }
}
