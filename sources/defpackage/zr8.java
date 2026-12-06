package defpackage;

import android.content.Context;
public final class zr8 implements Runnable {
    public final byte a;
    public final gs8 b;

    public zr8(gs8 gs8Var, byte b) {
        this.a = b;
        this.b = gs8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gs8 gs8Var = this.b;
        switch (b) {
            case 0:
                Context context = gs8Var.getContext();
                q11.u(context, "https://" + qh7.s1(gs8Var.P1).P2 + "/nft/" + gs8Var.u2.slug);
                return;
            case 1:
                try {
                    gs8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                gs8Var.f2.c(gs8Var.B2);
                return;
            default:
                gs8Var.F2[0].setVisibility(8);
                return;
        }
    }
}
