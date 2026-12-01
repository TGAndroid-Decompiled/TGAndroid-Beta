package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wv5 implements k86 {
    public final xv5 a;

    public wv5(xv5 xv5Var) {
        this.a = xv5Var;
    }

    @Override
    public final void b() {
        cw5 cw5Var = this.a.c;
        e eVar = cw5Var.K1;
        if (eVar instanceof in6) {
            in6 in6Var = (in6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = cw5Var.h1;
            y86 y86Var = new y86(1, in6Var.n);
            y86Var.T = in6Var.t0;
            y86Var.d0(tL_chatInviteExported);
            in6Var.presentFragment(y86Var);
        } else {
            y86 y86Var2 = new y86(1, cw5Var.W1);
            y86Var2.d0(cw5Var.h1);
            y86Var2.T = new vv5(this);
            cw5Var.K1.presentFragment(y86Var2);
        }
        cw5Var.dismiss();
    }

    @Override
    public final void e() {
        cw5 cw5Var = this.a.c;
        e eVar = cw5Var.K1;
        if (eVar instanceof in6) {
            ((in6) eVar).j0(cw5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = cw5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = fg7.s1(cw5Var.a).j1(-cw5Var.W1);
            ConnectionsManager.getInstance(cw5Var.a).sendRequest(tL_messages_editExportedChatInvite, new tv5(this, (byte) 0));
        }
        cw5Var.dismiss();
    }

    @Override
    public final void i() {
        cw5 cw5Var = this.a.c;
        e eVar = cw5Var.K1;
        if (eVar instanceof in6) {
            ((in6) eVar).e0(cw5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = cw5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = fg7.s1(cw5Var.a).j1(-cw5Var.W1);
            ConnectionsManager.getInstance(cw5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new tv5(this, (byte) 1));
        }
        cw5Var.dismiss();
    }

    @Override
    public final void h() {
    }
}
