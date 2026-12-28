package defpackage;

import org.telegram.ui.PremiumPreviewFragment;
public final class zi5 implements Runnable {
    public final byte a;
    public final jj5 b;

    public zi5(jj5 jj5Var, byte b) {
        this.a = b;
        this.b = jj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj5 jj5Var = this.b;
        switch (b) {
            case 0:
                jj5Var.finishFragment();
                return;
            case 1:
                jj5Var.s0();
                jj5Var.o0();
                return;
            case 2:
                jj5Var.getClass();
                jj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                return;
            default:
                jj5Var.n.postOnAnimation(new zi5(jj5Var, (byte) 1));
                return;
        }
    }
}
