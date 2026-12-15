package defpackage;

import android.content.Context;
public final class xt8 implements Runnable {
    public final byte a;
    public final eu8 b;

    public xt8(eu8 eu8Var, byte b) {
        this.a = b;
        this.b = eu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eu8 eu8Var = this.b;
        switch (b) {
            case 0:
                Context context = eu8Var.getContext();
                v11.u(context, "https://" + lj7.s1(eu8Var.P1).P2 + "/nft/" + eu8Var.u2.slug);
                return;
            case 1:
                try {
                    eu8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                eu8Var.f2.c(eu8Var.B2);
                return;
            default:
                eu8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
