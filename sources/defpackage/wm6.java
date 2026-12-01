package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wm6 implements gb9, ed {
    public final in6 a;

    public wm6(in6 in6Var) {
        this.a = in6Var;
    }

    @Override
    public final boolean c(int i, View view) {
        in6 in6Var = this.a;
        if ((i < in6Var.E || i >= in6Var.F) && (i < in6Var.I || i >= in6Var.J)) {
            return false;
        }
        ((fn6) view).y.callOnClick();
        try {
            view.performHapticFeedback(0, 2);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        TLRPC.TL_messages_deleteRevokedExportedChatInvites tL_messages_deleteRevokedExportedChatInvites = new TLRPC.TL_messages_deleteRevokedExportedChatInvites();
        in6 in6Var = this.a;
        tL_messages_deleteRevokedExportedChatInvites.peer = in6Var.getMessagesController().j1(-in6Var.n);
        long j = in6Var.f;
        if (j == in6Var.getUserConfig().e()) {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = in6Var.getMessagesController().q1(in6Var.getUserConfig().f());
        } else {
            tL_messages_deleteRevokedExportedChatInvites.admin_id = in6Var.getMessagesController().o1(j);
        }
        in6Var.d0 = true;
        in6Var.getConnectionsManager().sendRequest(tL_messages_deleteRevokedExportedChatInvites, new tm6(in6Var, (byte) 0));
    }
}
