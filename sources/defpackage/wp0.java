package defpackage;

import org.telegram.ui.ProfileActivity;
public final class wp0 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final long c;

    public wp0(long j, zw1 zw1Var) {
        this.a = (byte) 7;
        this.c = j;
        this.b = zw1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zw1 zw1Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                d51.b0(zw1Var).I(2131624237, on6.M0(2131744616, null), cm.V2(on6.H(',', "StarsGiveawaySentPopupInfo", (int) j))).k(true);
                return;
            case 1:
                zw1Var.getMessagesController().e3(0, j, true);
                return;
            case 2:
                zw1Var.h6.put(j, 0);
                ekc ekcVar = zw1Var.j2;
                if (ekcVar != null) {
                    ekcVar.setAllTopicsHidden(false);
                }
                if (j == zw1Var.v4) {
                    zw1Var.G0.J(false);
                    return;
                }
                return;
            case 3:
                zw1 zw1Var2 = this.b;
                w41 v = d51.v(zw1Var2.getParentActivity(), zw1Var2, null, 1, this.c, 1, zw1Var2.getThemedColor(j6c.oj), zw1Var2.getThemedColor(j6c.qj), 5000, true, null);
                v.k = true;
                v.k(true);
                return;
            case 4:
                zw1Var.presentFragment(zw1.ka(j));
                return;
            case 5:
                zw1Var.presentFragment(ProfileActivity.i3(j));
                return;
            case 6:
                zw1Var.k9(j);
                return;
            default:
                zw1Var.presentFragment(new ProfileActivity(ny6.i(j, "user_id"), null));
                return;
        }
    }

    public wp0(zw1 zw1Var, long j, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = j;
    }
}
