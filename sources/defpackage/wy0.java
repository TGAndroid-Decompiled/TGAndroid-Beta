package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class wy0 implements Runnable {
    public final byte a;
    public final jz0 b;

    public wy0(jz0 jz0Var, byte b) {
        this.a = b;
        this.b = jz0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                az0 az0Var = jz0Var.c;
                cm.E2(az0Var);
                jz0Var.i1.getLayoutContainer().addView(az0Var);
                return;
            case 1:
                jz0Var.dismiss();
                return;
            case 2:
                try {
                    jz0Var.C();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 3:
                jz0Var.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                e S2 = LaunchActivity.S();
                jz0Var.dismiss();
                if (S2 != null && !(S2 instanceof vbd)) {
                    S2.presentFragment(new vbd());
                    return;
                }
                return;
            case 5:
                jz0Var.dismiss();
                v18.f(ztc.w0).k(193, new Object[0]);
                cm.g3(new us6((byte) 18), 220L);
                return;
            default:
                jz0Var.e0 = true;
                jz0Var.f0 = true;
                return;
        }
    }
}
