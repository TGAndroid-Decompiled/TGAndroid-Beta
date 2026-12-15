package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class zu1 implements Runnable {
    public final byte a;
    public final qv1 b;

    public zu1(qv1 qv1Var, byte b) {
        this.a = b;
        this.b = qv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qv1 qv1Var = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = qv1Var.a;
                gw1Var.v5 = null;
                gw1Var.w5 = null;
                return;
            case 1:
                gw1 gw1Var2 = qv1Var.a;
                new ot8((e) gw1Var2, 8, true).show();
                gw1Var2.getMessagesController().P3();
                return;
            case 2:
                gw1 gw1Var3 = qv1Var.a;
                new ot8((e) gw1Var3, 8, true).show();
                gw1Var3.getMessagesController().P3();
                return;
            case 3:
                gw1 gw1Var4 = qv1Var.a;
                new ot8((e) gw1Var4, 8, true).show();
                gw1Var4.getMessagesController().P3();
                return;
            case 4:
                qv1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 5:
                gw1 gw1Var5 = qv1Var.a;
                gw1Var5.v5 = null;
                gw1Var5.w5 = null;
                return;
            case 6:
                qv1Var.a.a0.n1();
                return;
            case 7:
                qv1Var.a.a0.n1();
                return;
            case 8:
                gw1 gw1Var6 = qv1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.Y0 = true;
                gw1Var6.presentFragment(themeActivity);
                return;
            default:
                gw1 gw1Var7 = qv1Var.a;
                gw1Var7.showDialog(new ot8((e) gw1Var7, 39, false));
                return;
        }
    }
}
