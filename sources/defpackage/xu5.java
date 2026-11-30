package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xu5 implements b86 {
    public final yu5 a;

    public xu5(yu5 yu5Var) {
        this.a = yu5Var;
    }

    @Override
    public final void b(TLRPC.TL_chatInviteExported tL_chatInviteExported, TLObject tLObject) {
        int i;
        nf1 nf1Var = this.a.a.c.d2;
        if (nf1Var != null) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = new TLRPC.TL_channelAdminLogEvent();
            TLRPC.TL_channelAdminLogEventActionExportedInviteEdit tL_channelAdminLogEventActionExportedInviteEdit = new TLRPC.TL_channelAdminLogEventActionExportedInviteEdit();
            tL_channelAdminLogEventActionExportedInviteEdit.new_invite = tL_chatInviteExported;
            tL_channelAdminLogEventActionExportedInviteEdit.prev_invite = tL_chatInviteExported;
            tL_channelAdminLogEvent.action = tL_channelAdminLogEventActionExportedInviteEdit;
            tL_channelAdminLogEvent.date = (int) (System.currentTimeMillis() / 1000);
            yf1 yf1Var = nf1Var.a;
            tL_channelAdminLogEvent.user_id = wec.h(yf1Var.getAccountInstance().a).n;
            i = ((e) yf1Var).currentAccount;
            if (new a77(i, tL_channelAdminLogEvent, yf1Var.p0, yf1Var.o0, yf1Var.f, yf1Var.U, true).U >= 0) {
                yf1Var.N0();
                yf1Var.F.f();
                yf1Var.X0();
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
