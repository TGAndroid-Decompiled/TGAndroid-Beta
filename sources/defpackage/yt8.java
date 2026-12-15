package defpackage;

import android.content.Context;
public final class yt8 implements Runnable {
    public final byte a;
    public final fu8 b;

    public yt8(fu8 fu8Var, byte b) {
        this.a = b;
        this.b = fu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fu8 fu8Var = this.b;
        switch (b) {
            case 0:
                Context context = fu8Var.getContext();
                v11.u(context, "https://" + mj7.s1(fu8Var.P1).P2 + "/nft/" + fu8Var.u2.slug);
                return;
            case 1:
                try {
                    fu8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                fu8Var.f2.c(fu8Var.B2);
                return;
            default:
                fu8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
