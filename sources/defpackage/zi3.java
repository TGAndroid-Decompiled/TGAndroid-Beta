package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class zi3 implements Runnable {
    public final byte a;
    public final kj3 b;

    public zi3(kj3 kj3Var, byte b) {
        this.a = b;
        this.b = kj3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kj3 kj3Var = this.b;
        switch (b) {
            case 0:
                kj3Var.p(true, false);
                return;
            case 1:
                sm5 sm5Var = kj3Var.K;
                if (sm5Var != null) {
                    sm5Var.f(true);
                }
                kj3Var.f0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            default:
                kj3Var.c();
                return;
        }
    }
}
