package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class x09 implements uf2 {
    public final TLRPC.Chat a;
    public final xf2 b;
    public final ProfileActivity c;

    public x09(ProfileActivity profileActivity, TLRPC.Chat chat, xf2 xf2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = xf2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        int i;
        ProfileActivity profileActivity = this.c;
        UndoView undoView = profileActivity.M;
        long j = -profileActivity.f1;
        if (profileActivity.F2.megagroup) {
            i = 10;
        } else {
            i = 9;
        }
        undoView.m(j, user, i);
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLRPC.Chat chat;
        ProfileActivity profileActivity = this.c;
        profileActivity.removeSelfFromStack();
        TLRPC.User Z1 = profileActivity.getMessagesController().Z1(Long.valueOf(profileActivity.e1));
        if (Z1 != null && (chat = this.a) != null && profileActivity.e1 != 0) {
            xf2 xf2Var = this.b;
            if (xf2Var.R && xf2Var.getParentLayout() != null) {
                for (e eVar : xf2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof fh1) {
                        fh1 fh1Var = (fh1) eVar;
                        fh1Var.a1();
                        bm.g3(new w38(fh1Var, Z1, chat, (byte) 24));
                        return;
                    }
                }
            }
        }
    }
}
