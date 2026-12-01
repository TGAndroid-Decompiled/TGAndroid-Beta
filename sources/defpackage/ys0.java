package defpackage;

import android.text.SpannableStringBuilder;
public final class ys0 implements Runnable {
    public final byte a;
    public final mt0 b;

    public ys0(mt0 mt0Var, byte b) {
        this.a = b;
        this.b = mt0Var;
    }

    @Override
    public final void run() {
        boolean z;
        String H;
        byte b = this.a;
        mt0 mt0Var = this.b;
        switch (b) {
            case 0:
                ys0 ys0Var = mt0Var.t0;
                int currentTime = mt0Var.getConnectionsManager().getCurrentTime();
                tb tbVar = mt0Var.b0;
                if (mt0Var.Z <= 0 && mt0Var.Q <= currentTime) {
                    z = false;
                } else {
                    z = true;
                }
                tbVar.setEnabled(z);
                int i = mt0Var.Q;
                tb tbVar2 = mt0Var.b0;
                if (currentTime < i) {
                    tbVar2.i(ue6.M0(2131752941, null), true, true);
                    if (mt0Var.s0 == null) {
                        mt0Var.s0 = new SpannableStringBuilder("l");
                        zn2 zn2Var = new zn2(2131231983, 0);
                        zn2Var.n = 1;
                        mt0Var.s0.setSpan(zn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) mt0Var.s0).append((CharSequence) mt0.w0(mt0Var.Q - currentTime));
                    mt0Var.b0.g(spannableStringBuilder, true);
                    h31 h31Var = mt0Var.k0;
                    if (h31Var != null) {
                        l21 l21Var = h31Var.e;
                        if ((l21Var instanceof o21) && l21Var.isAttachedToWindow()) {
                            jm9.q(null, null, 2131752925, new Object[]{mt0.w0(mt0Var.Q - currentTime)}, ((o21) mt0Var.k0.e).b);
                        }
                    }
                    gl.r(ys0Var);
                    gl.e3(ys0Var, 1000L);
                    return;
                }
                tbVar2.g(null, true);
                tb tbVar3 = mt0Var.b0;
                if (mt0Var.Y) {
                    H = ue6.M0(2131752942, null);
                } else {
                    H = ue6.H(' ', "BotStarsButtonWithdrawShort", (int) mt0Var.Z);
                }
                tbVar3.i(i4b.Y0(false, H, mt0Var.d0), true, true);
                return;
            case 1:
                mt0Var.t0();
                return;
            case 2:
                y01.u(mt0Var.getParentActivity(), ue6.M0(2131752929, null));
                return;
            case 3:
                mt0Var.r0();
                return;
            case 4:
                y01.u(mt0Var.getParentActivity(), ue6.M0(2131753005, null));
                return;
            case 5:
                y01.u(mt0Var.getParentActivity(), ue6.M0(2131753025, null));
                return;
            default:
                mt0Var.c0.setLoading(false);
                return;
        }
    }
}
