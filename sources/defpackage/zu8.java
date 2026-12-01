package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;
public final class zu8 implements qe2 {
    public final TLRPC.Chat a;
    public final te2 b;
    public final ProfileActivity c;

    public zu8(ProfileActivity profileActivity, TLRPC.Chat chat, te2 te2Var) {
        this.c = profileActivity;
        this.a = chat;
        this.b = te2Var;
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
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1));
        if (X1 != null && (chat = this.a) != null && profileActivity.e1 != 0) {
            te2 te2Var = this.b;
            if (te2Var.R && te2Var.getParentLayout() != null) {
                for (e eVar : te2Var.getParentLayout().getFragmentStack()) {
                    if (eVar instanceof kg1) {
                        kg1 kg1Var = (kg1) eVar;
                        kg1Var.Z0();
                        gl.d3(new la8(kg1Var, X1, chat, (byte) 14));
                        return;
                    }
                }
            }
        }
    }
}
