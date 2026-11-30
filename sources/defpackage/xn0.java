package defpackage;

import org.telegram.ui.ProfileActivity;
public final class xn0 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final long c;

    public xn0(long j, cv1 cv1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = cv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cv1 cv1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                e31.b0(cv1Var).I(2131624223, sc6.M0(2131744741, null), gl.T2(sc6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                cv1Var.getMessagesController().e3(0, j, true);
                return;
            case 2:
                cv1Var.e6.put(j, 0);
                c4c c4cVar = cv1Var.g2;
                if (c4cVar != null) {
                    c4cVar.setAllTopicsHidden(false);
                }
                if (j == cv1Var.s4) {
                    cv1Var.D0.J(false);
                    return;
                }
                return;
            case 3:
                cv1 cv1Var2 = this.b;
                w21 v = e31.v(cv1Var2.getParentActivity(), cv1Var2, null, 1, this.c, 1, cv1Var2.getThemedColor(pqb.wj), cv1Var2.getThemedColor(pqb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                cv1Var.presentFragment(cv1.ga(j));
                return;
            case 5:
                cv1Var.presentFragment(ProfileActivity.P2(j));
                return;
            case 6:
                cv1Var.g9(j);
                return;
            default:
                cv1Var.presentFragment(new ProfileActivity(uv6.k(j, "user_id"), null));
                return;
        }
    }

    public xn0(cv1 cv1Var, long j, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = j;
    }
}
