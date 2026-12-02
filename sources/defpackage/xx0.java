package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class xx0 implements Runnable {
    public final byte a;
    public final ky0 b;

    public xx0(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                by0 by0Var = ky0Var.c;
                ol.C2(by0Var);
                ky0Var.f1.getLayoutContainer().addView(by0Var);
                return;
            case 1:
                ky0Var.dismiss();
                return;
            case 2:
                try {
                    ky0Var.E();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 3:
                ky0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                ky0Var.dismiss();
                es7.f(ygc.t0).k(191, new Object[0]);
                ol.e3(new rk6((byte) 18), 220L);
                return;
            default:
                ky0Var.b0 = true;
                ky0Var.c0 = true;
                return;
        }
    }
}
