package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xg2 implements ah2 {
    public final hh2 a;

    public xg2(hh2 hh2Var) {
        this.a = hh2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.w0(user);
    }

    @Override
    public final void b(long j) {
        hh2 hh2Var = this.a;
        ye7 messagesController = hh2Var.getMessagesController();
        ArrayList arrayList = hh2Var.F;
        zj6 zj6Var = hh2Var.K;
        TLRPC.User Y1 = messagesController.Y1(Long.valueOf(j));
        if (Y1 != null) {
            hm.d3(new hb2(this, Y1, (byte) 17), 200L);
        }
        if (zj6Var.f(j) == null) {
            bh2 A0 = hh2Var.A0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = Y1.id;
            tL_channelParticipantAdmin.date = hh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = aec.h(hh2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            zj6Var.k(Y1.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new ta((byte) 26));
            hh2Var.D0(A0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            hh2 hh2Var = this.a;
            zj6 zj6Var = hh2Var.K;
            ArrayList arrayList = hh2Var.F;
            if (zj6Var.f(j) == null) {
                bh2 A0 = hh2Var.A0();
                arrayList.add(tLObject);
                hh2Var.K.k(j, tLObject);
                Collections.sort(arrayList, new ta((byte) 26));
                hh2Var.D0(A0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}
