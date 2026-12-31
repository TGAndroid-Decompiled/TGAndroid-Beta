package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class vx0 implements Runnable {
    public final byte a;
    public final xx0 b;

    public vx0(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                ?? tLMethod = new TLMethod();
                cy0 cy0Var = xx0Var.d;
                tLMethod.bot = gg7.w1(cy0Var.L).s1(cy0Var.M);
                tLMethod.enabled = false;
                ConnectionsManager.getInstance(cy0Var.L).sendRequest(tLMethod, new wx0(xx0Var, (byte) 1));
                return;
            case 1:
                cy0 cy0Var2 = xx0Var.d;
                gs0.d(cy0Var2.getContext(), cy0Var2.L, cy0Var2.M).k(false, null);
                return;
            default:
                cy0 cy0Var3 = xx0Var.d;
                e T = LaunchActivity.T();
                if (T != null && T.getParentLayout() != null) {
                    fo5 parentLayout = T.getParentLayout();
                    T.presentFragment(ProfileActivity.m3(cy0Var3.M));
                    pm.k3(parentLayout, "botPermissionLocation");
                    cy0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
