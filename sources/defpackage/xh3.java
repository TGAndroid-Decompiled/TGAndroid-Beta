package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class xh3 implements Runnable {
    public final byte a;
    public final ji3 b;

    public xh3(ji3 ji3Var, byte b) {
        this.a = b;
        this.b = ji3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ji3 ji3Var = this.b;
        switch (b) {
            case 0:
                ji3Var.p(true, false);
                return;
            case 1:
                wj5 wj5Var = ji3Var.N;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                ji3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                ji3Var.c();
                return;
        }
    }
}
