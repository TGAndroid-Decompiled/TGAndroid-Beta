package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class yb0 implements Runnable {
    public final byte a;
    public final oc0 b;

    public yb0(oc0 oc0Var, byte b) {
        this.a = b;
        this.b = oc0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oc0 oc0Var = this.b;
        switch (b) {
            case 0:
                if (!oc0Var.V) {
                    if (oc0Var.O > 0.0f) {
                        if (oc0Var.N != null) {
                            oc0Var.F = 1.0f;
                            oc0Var.G = true;
                        }
                        hm.t1(oc0Var.fragmentView);
                        return;
                    }
                    oc0Var.l0(!oc0Var.a.w, true, false);
                    return;
                }
                return;
            default:
                oc0Var.getClass();
                oc0Var.presentFragment(new PremiumPreviewFragment(0, "avatar"));
                return;
        }
    }
}
