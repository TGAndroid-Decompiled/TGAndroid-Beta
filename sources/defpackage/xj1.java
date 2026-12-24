package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class xj1 implements Runnable {
    public final byte a;
    public final sk1 b;
    public final int c;

    public xj1(sk1 sk1Var, int i, byte b) {
        this.a = b;
        this.b = sk1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                s11.u(sk1Var.getContext(), wi6.M0(i, null));
                return;
            case 1:
                xj1 xj1Var = sk1Var.f1;
                cu0 cu0Var = sk1Var.O0;
                b41.e();
                if (sk1Var.D0.amount < pk7.u1(i).n4.F2.f()) {
                    sk1Var.M0 = true;
                    f = sk1Var.D0.amount;
                    sk1Var.N0 = f;
                } else {
                    sk1Var.M0 = false;
                    f = pk7.u1(i).n4.F2.f();
                    sk1Var.N0 = f;
                }
                sk1Var.L0 = true;
                cu0Var.setText(Long.toString(f));
                cu0Var.setSelection(cu0Var.getText().length());
                sk1Var.L0 = false;
                bm.r(xj1Var);
                xj1Var.run();
                return;
            default:
                xj1 xj1Var2 = sk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                hk1 hk1Var = sk1Var.G0;
                if (sk1Var.N0 <= 0 && sk1Var.B0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                hk1Var.setEnabled(z);
                if (currentTime < sk1Var.B0) {
                    hk1Var.i(wi6.M0(2131748029, null), true, true);
                    if (sk1Var.e1 == null) {
                        sk1Var.e1 = new SpannableStringBuilder("l");
                        gp2 gp2Var = new gp2(2131231989, 0);
                        gp2Var.n = 1;
                        sk1Var.e1.setSpan(gp2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) sk1Var.e1).append((CharSequence) fu0.y0(sk1Var.B0 - currentTime));
                    hk1Var.g(spannableStringBuilder, true);
                    b41 b41Var = sk1Var.P0;
                    if (b41Var != null) {
                        f31 f31Var = b41Var.e;
                        if ((f31Var instanceof i31) && f31Var.isAttachedToWindow()) {
                            nu9.r(null, null, 2131752927, new Object[]{fu0.y0(sk1Var.B0 - currentTime)}, ((i31) sk1Var.P0.e).b);
                        }
                    }
                    bm.r(xj1Var2);
                    bm.h3(xj1Var2, 1000L);
                    return;
                }
                hk1Var.g(null, true);
                if (sk1Var.M0) {
                    H = wi6.M0(2131748030, null);
                } else {
                    H = wi6.H(' ', "MonetizationStarsWithdraw", (int) sk1Var.N0);
                }
                hk1Var.i(fbb.a1(false, H, sk1Var.H0), true, true);
                return;
        }
    }
}
