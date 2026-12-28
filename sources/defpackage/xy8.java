package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class xy8 implements if2 {
    public final tub a;
    public final lf2 b;
    public final ProfileActivity c;

    public xy8(ProfileActivity profileActivity, tub tubVar, lf2 lf2Var) {
        this.c = profileActivity;
        this.a = tubVar;
        this.b = lf2Var;
    }

    @Override
    public final void a(qzc qzcVar) {
        int i;
        ProfileActivity profileActivity = this.c;
        UndoView undoView = profileActivity.P;
        long j = -profileActivity.i1;
        if (profileActivity.I2.megagroup) {
            i = 10;
        } else {
            i = 9;
        }
        undoView.m(j, qzcVar, i);
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        tub tubVar;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        qzc b2 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
        if (b2 != null && (tubVar = this.a) != null && profileActivity.h1 != 0) {
            lf2 lf2Var = this.b;
            if (lf2Var.U && lf2Var.getParentLayout() != null) {
                for (e eVar : lf2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof jh1) {
                        jh1 jh1Var = (jh1) eVar;
                        jh1Var.h1();
                        nm.h3(new o28(jh1Var, b2, tubVar, (byte) 25));
                        return;
                    }
                }
            }
        }
    }
}
