package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xv5 implements l86 {
    public final yv5 a;

    public xv5(yv5 yv5Var) {
        this.a = yv5Var;
    }

    @Override
    public final void b() {
        dw5 dw5Var = this.a.c;
        e eVar = dw5Var.K1;
        if (eVar instanceof jn6) {
            jn6 jn6Var = (jn6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = dw5Var.h1;
            z86 z86Var = new z86(1, jn6Var.n);
            z86Var.T = jn6Var.t0;
            z86Var.c0(tL_chatInviteExported);
            jn6Var.presentFragment(z86Var);
        } else {
            z86 z86Var2 = new z86(1, dw5Var.W1);
            z86Var2.c0(dw5Var.h1);
            z86Var2.T = new wv5(this);
            dw5Var.K1.presentFragment(z86Var2);
        }
        dw5Var.dismiss();
    }

    @Override
    public final void e() {
        dw5 dw5Var = this.a.c;
        e eVar = dw5Var.K1;
        if (eVar instanceof jn6) {
            ((jn6) eVar).i0(dw5Var.h1);
        } else {
            TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
            tL_messages_editExportedChatInvite.link = dw5Var.h1.link;
            tL_messages_editExportedChatInvite.revoked = true;
            tL_messages_editExportedChatInvite.peer = fg7.s1(dw5Var.a).j1(-dw5Var.W1);
            ConnectionsManager.getInstance(dw5Var.a).sendRequest(tL_messages_editExportedChatInvite, new uv5(this, (byte) 0));
        }
        dw5Var.dismiss();
    }

    @Override
    public final void h() {
        dw5 dw5Var = this.a.c;
        e eVar = dw5Var.K1;
        if (eVar instanceof jn6) {
            ((jn6) eVar).d0(dw5Var.h1);
        } else {
            TLRPC.TL_messages_deleteExportedChatInvite tL_messages_deleteExportedChatInvite = new TLRPC.TL_messages_deleteExportedChatInvite();
            tL_messages_deleteExportedChatInvite.link = dw5Var.h1.link;
            tL_messages_deleteExportedChatInvite.peer = fg7.s1(dw5Var.a).j1(-dw5Var.W1);
            ConnectionsManager.getInstance(dw5Var.a).sendRequest(tL_messages_deleteExportedChatInvite, new uv5(this, (byte) 1));
        }
        dw5Var.dismiss();
    }

    @Override
    public final void f() {
    }
}
