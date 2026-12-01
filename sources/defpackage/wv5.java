package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wv5 implements y86 {
    public final xv5 a;

    public wv5(xv5 xv5Var) {
        this.a = xv5Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        zf1 zf1Var = this.a.a.c.Z1;
        if (zf1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            kg1 kg1Var = zf1Var.a;
            tL_channelAdminLogEvent.user_id = bgc.h(kg1Var.getAccountInstance().a).n;
            i = ((e) kg1Var).currentAccount;
            if (new a87(i, tL_channelAdminLogEvent, kg1Var.p0, kg1Var.o0, kg1Var.f, kg1Var.U, true).U >= 0) {
                kg1Var.N0();
                kg1Var.F.f();
                kg1Var.X0();
            }
        }
    }

    @Override
    public final void a(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }

    @Override
    public final void c(TLObject tLObject) {
    }
}
