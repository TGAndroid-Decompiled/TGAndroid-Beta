package defpackage;

import org.telegram.ui.ProfileActivity;
public final class xo0 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final long c;

    public xo0(long j, zv1 zv1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = zv1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zv1 zv1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                d41.b0(zv1Var).I(2131624221, nd6.M0(2131744717, null), hm.S2(nd6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                zv1Var.getMessagesController().f3(0, j, true);
                return;
            case 2:
                zv1Var.e6.put(j, 0);
                m4c m4cVar = zv1Var.g2;
                if (m4cVar != null) {
                    m4cVar.setAllTopicsHidden(false);
                }
                if (j == zv1Var.s4) {
                    zv1Var.D0.J(false);
                    return;
                }
                return;
            case 3:
                zv1 zv1Var2 = this.b;
                v31 v = d41.v(zv1Var2.getParentActivity(), zv1Var2, null, 1, this.c, 1, zv1Var2.getThemedColor(brb.wj), zv1Var2.getThemedColor(brb.yj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                zv1Var.presentFragment(zv1.ha(j));
                return;
            case 5:
                zv1Var.presentFragment(ProfileActivity.S2(j));
                return;
            case 6:
                zv1Var.h9(j);
                return;
            default:
                zv1Var.presentFragment(new ProfileActivity(ow6.k(j, "user_id"), null));
                return;
        }
    }

    public xo0(zv1 zv1Var, long j, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = j;
    }
}
