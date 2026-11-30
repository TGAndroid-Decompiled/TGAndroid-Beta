package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yu5 implements o76 {
    public final zu5 a;

    public yu5(zu5 zu5Var) {
        this.a = zu5Var;
    }

    @Override
    public final void b() {
        ev5 ev5Var = this.a.c;
        e eVar = ev5Var.O1;
        if (eVar instanceof lm6) {
            lm6 lm6Var = (lm6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = ev5Var.l1;
            c86 c86Var = new c86(1, lm6Var.n);
            c86Var.T = lm6Var.t0;
            c86Var.c0(tL_chatInviteExported);
            lm6Var.presentFragment(c86Var);
        } else {
            c86 c86Var2 = new c86(1, ev5Var.a2);
            c86Var2.c0(ev5Var.l1);
            c86Var2.T = new xu5(this);
            ev5Var.O1.presentFragment(c86Var2);
        }
        ev5Var.dismiss();
    }

    @Override
    public final void e() {
        ev5 ev5Var = this.a.c;
        e eVar = ev5Var.O1;
        if (eVar instanceof lm6) {
            ((lm6) eVar).i0(ev5Var.l1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = ev5Var.l1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = ef7.s1(ev5Var.a).j1(-ev5Var.a2);
            ConnectionsManager.getInstance(ev5Var.a).sendRequest(tL_messages_editExportedChatInvite, new wu5(this, (byte) 0));
        }
        ev5Var.dismiss();
    }

    @Override
    public final void i() {
        ev5 ev5Var = this.a.c;
        e eVar = ev5Var.O1;
        if (eVar instanceof lm6) {
            ((lm6) eVar).d0(ev5Var.l1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = ev5Var.l1.link;
            tL_messages_deleteExportedChatInvite.peer = ef7.s1(ev5Var.a).j1(-ev5Var.a2);
            ConnectionsManager.getInstance(ev5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new wu5(this, (byte) 1));
        }
        ev5Var.dismiss();
    }

    @Override
    public final void h() {
    }
}
