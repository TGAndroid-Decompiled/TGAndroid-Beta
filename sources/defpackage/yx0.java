package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class yx0 implements Runnable {
    public final byte a;
    public final ay0 b;

    public yx0(ay0 ay0Var, byte b) {
        this.a = b;
        this.b = ay0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                TL_bots.toggleUserEmojiStatusPermission toggleuseremojistatuspermission = new TL_bots.toggleUserEmojiStatusPermission();
                fy0 fy0Var = ay0Var.d;
                toggleuseremojistatuspermission.bot = lj7.s1(fy0Var.I).o1(fy0Var.J);
                toggleuseremojistatuspermission.enabled = false;
                ConnectionsManager.getInstance(fy0Var.I).sendRequest(toggleuseremojistatuspermission, new zx0(ay0Var, (byte) 1));
                return;
            case 1:
                fy0 fy0Var2 = ay0Var.d;
                cs0.d(fy0Var2.getContext(), fy0Var2.I, fy0Var2.J).k(false, null);
                return;
            default:
                fy0 fy0Var3 = ay0Var.d;
                e S = LaunchActivity.S();
                if (S != null && S.getParentLayout() != null) {
                    fr5 parentLayout = S.getParentLayout();
                    S.presentFragment(ProfileActivity.b3(fy0Var3.J));
                    bm.i3(parentLayout, "botPermissionLocation");
                    fy0Var3.m(true);
                    return;
                }
                return;
        }
    }
}
