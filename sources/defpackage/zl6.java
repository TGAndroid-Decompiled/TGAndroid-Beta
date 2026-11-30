package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class zl6 implements ha9, fd {
    public final lm6 a;

    public zl6(lm6 lm6Var) {
        this.a = lm6Var;
    }

    @Override
    public final boolean d(int i, View view) {
        lm6 lm6Var = this.a;
        if ((i < lm6Var.E || i >= lm6Var.F) && (i < lm6Var.I || i >= lm6Var.J)) {
            return false;
        }
        ((im6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        lm6 lm6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = lm6Var.getMessagesController().j1(-lm6Var.n);
        long j = lm6Var.f;
        if (j == lm6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = lm6Var.getMessagesController().q1(lm6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = lm6Var.getMessagesController().o1(j);
        }
        lm6Var.d0 = true;
        lm6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new wl6(lm6Var, (byte) 0));
    }
}
