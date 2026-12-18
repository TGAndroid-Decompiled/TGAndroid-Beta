package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.tgnet.ConnectionsManager;
public final class wk1 implements Runnable {
    public final byte a;
    public final rl1 b;
    public final int c;

    public wk1(rl1 rl1Var, int i, byte b) {
        this.a = b;
        this.b = rl1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        long f;
        boolean z;
        String H;
        byte b = this.a;
        int i = this.c;
        rl1 rl1Var = this.b;
        switch (b) {
            case 0:
                l21.u(rl1Var.getContext(), on6.M0(i, null));
                return;
            case 1:
                wk1 wk1Var = rl1Var.i1;
                uu0 uu0Var = rl1Var.R0;
                w41.e();
                if (rl1Var.G0.amount < ep7.s1(i).q4.A2.f()) {
                    rl1Var.P0 = true;
                    f = rl1Var.G0.amount;
                    rl1Var.Q0 = f;
                } else {
                    rl1Var.P0 = false;
                    f = ep7.s1(i).q4.A2.f();
                    rl1Var.Q0 = f;
                }
                rl1Var.O0 = true;
                uu0Var.setText(Long.toString(f));
                uu0Var.setSelection(uu0Var.getText().length());
                rl1Var.O0 = false;
                cm.r(wk1Var);
                wk1Var.run();
                return;
            default:
                wk1 wk1Var2 = rl1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                gl1 gl1Var = rl1Var.J0;
                if (rl1Var.Q0 <= 0 && rl1Var.E0 <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                gl1Var.setEnabled(z);
                if (currentTime < rl1Var.E0) {
                    gl1Var.i(on6.M0(2131748042, null), true, true);
                    if (rl1Var.h1 == null) {
                        rl1Var.h1 = new SpannableStringBuilder("l");
                        mq2 mq2Var = new mq2(2131231989, 0);
                        mq2Var.n = 1;
                        rl1Var.h1.setSpan(mq2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) rl1Var.h1).append((CharSequence) xu0.F0(rl1Var.E0 - currentTime));
                    gl1Var.g(spannableStringBuilder, true);
                    w41 w41Var = rl1Var.S0;
                    if (w41Var != null) {
                        a41 a41Var = w41Var.e;
                        if ((a41Var instanceof d41) && a41Var.isAttachedToWindow()) {
                            le9.r(null, null, 2131752927, new Object[]{xu0.F0(rl1Var.E0 - currentTime)}, ((d41) rl1Var.S0.e).b);
                        }
                    }
                    cm.r(wk1Var2);
                    cm.g3(wk1Var2, 1000L);
                    return;
                }
                gl1Var.g(null, true);
                if (rl1Var.P0) {
                    H = on6.M0(2131748043, null);
                } else {
                    H = on6.H(' ', "MonetizationStarsWithdraw", (int) rl1Var.Q0);
                }
                gl1Var.i(fhb.h1(false, H, rl1Var.K0), true, true);
                return;
        }
    }
}
