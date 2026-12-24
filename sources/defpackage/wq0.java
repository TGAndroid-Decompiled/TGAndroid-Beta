package defpackage;

import org.telegram.ui.ProfileActivity;
public final class wq0 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final long c;

    public wq0(long j, yx1 yx1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = yx1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yx1 yx1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                d61.b0(yx1Var).I(2131624238, xo6.M0(2131744542, null), cn.W2(xo6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                yx1Var.getMessagesController().i3(0, j, true);
                return;
            case 2:
                yx1Var.i6.put(j, 0);
                imc imcVar = yx1Var.k2;
                if (imcVar != null) {
                    imcVar.setAllTopicsHidden(false);
                }
                if (j == yx1Var.w4) {
                    yx1Var.H0.J(false);
                    return;
                }
                return;
            case 3:
                yx1 yx1Var2 = this.b;
                w51 v = d61.v(yx1Var2.getParentActivity(), yx1Var2, null, 1, this.c, 1, yx1Var2.getThemedColor(l8c.oj), yx1Var2.getThemedColor(l8c.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                yx1Var.presentFragment(yx1.na(j));
                return;
            case 5:
                yx1Var.presentFragment(ProfileActivity.m3(j));
                return;
            case 6:
                yx1Var.n9(j);
                return;
            default:
                yx1Var.presentFragment(new ProfileActivity(yz6.i(j, "user_id"), null));
                return;
        }
    }

    public wq0(yx1 yx1Var, long j, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = j;
    }
}
