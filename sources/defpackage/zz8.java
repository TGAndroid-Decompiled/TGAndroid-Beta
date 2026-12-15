package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class zz8 implements uf2 {
    public final nm3 a;
    public final a09 b;

    public zz8(a09 a09Var, nm3 nm3Var) {
        this.b = a09Var;
        this.a = nm3Var;
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        ProfileActivity profileActivity = this.b.b;
        profileActivity.N1 = true;
        this.a.removeSelfFromStack();
        ov7 notificationCenter = profileActivity.getNotificationCenter();
        int i2 = ov7.s;
        notificationCenter.n(profileActivity, i2);
        profileActivity.getNotificationCenter().k(i2, new Object[0]);
    }

    @Override
    public final void a(TLRPC.User user) {
    }
}
