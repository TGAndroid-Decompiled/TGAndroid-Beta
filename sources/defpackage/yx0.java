package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class yx0 implements Runnable {
    public final byte a;
    public final ly0 b;

    public yx0(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                cy0 cy0Var = ly0Var.c;
                pl.D2(cy0Var);
                ly0Var.f1.getLayoutContainer().addView(cy0Var);
                return;
            case 1:
                ly0Var.dismiss();
                return;
            case 2:
                try {
                    ly0Var.E();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 3:
                ly0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                ly0Var.dismiss();
                rt7.f(nic.t0).k(193, new Object[0]);
                pl.f3(new cl6((byte) 18), 220L);
                return;
            default:
                ly0Var.b0 = true;
                ly0Var.c0 = true;
                return;
        }
    }
}
