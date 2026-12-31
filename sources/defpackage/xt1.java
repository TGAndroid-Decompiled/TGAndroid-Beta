package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class xt1 implements Runnable {
    public final byte a;
    public final iu1 b;

    public xt1(iu1 iu1Var, byte b) {
        this.a = b;
        this.b = iu1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iu1 iu1Var = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = iu1Var.a;
                new gq8((e) wu1Var, 8, true).show();
                wu1Var.getMessagesController().T3();
                return;
            case 1:
                wu1 wu1Var2 = iu1Var.a;
                new gq8((e) wu1Var2, 8, true).show();
                wu1Var2.getMessagesController().T3();
                return;
            case 2:
                wu1 wu1Var3 = iu1Var.a;
                new gq8((e) wu1Var3, 8, true).show();
                wu1Var3.getMessagesController().T3();
                return;
            case 3:
                iu1Var.a.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                return;
            case 4:
                wu1 wu1Var4 = iu1Var.a;
                wu1Var4.showDialog(new gq8((e) wu1Var4, 39, false));
                return;
            case 5:
                wu1 wu1Var5 = iu1Var.a;
                wu1Var5.A5 = null;
                wu1Var5.B5 = null;
                return;
            case 6:
                wu1 wu1Var6 = iu1Var.a;
                wu1Var6.A5 = null;
                wu1Var6.B5 = null;
                return;
            case 7:
                iu1Var.a.e0.v1();
                return;
            case 8:
                iu1Var.a.e0.v1();
                return;
            default:
                wu1 wu1Var7 = iu1Var.a;
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                wu1Var7.presentFragment(themeActivity);
                return;
        }
    }
}
