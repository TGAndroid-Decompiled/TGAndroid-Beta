package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class vz0 implements Runnable {
    public final byte a;
    public final i01 b;

    public vz0(i01 i01Var, byte b) {
        this.a = b;
        this.b = i01Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                zz0 zz0Var = i01Var.c;
                cn.F2(zz0Var);
                i01Var.i1.getLayoutContainer().addView(zz0Var);
                return;
            case 1:
                i01Var.dismiss();
                return;
            case 2:
                try {
                    i01Var.D();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 3:
                i01Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new PremiumPreviewFragment(0, "create_bot"));
                    return;
                }
                return;
            case 4:
                i01Var.dismiss();
                j38.f(hwc.w0).k(193, new Object[0]);
                cn.h3(new hz6((byte) 17), 220L);
                return;
            default:
                i01Var.e0 = true;
                i01Var.f0 = true;
                return;
        }
    }
}
