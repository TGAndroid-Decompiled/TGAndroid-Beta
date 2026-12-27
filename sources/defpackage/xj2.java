package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xj2 implements ak2 {
    public final hk2 a;

    public xj2(hk2 hk2Var) {
        this.a = hk2Var;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.a.E0(user);
    }

    @Override
    public final void b(long j) {
        hk2 hk2Var = this.a;
        kq7 messagesController = hk2Var.getMessagesController();
        ArrayList arrayList = hk2Var.I;
        fv6 fv6Var = hk2Var.N;
        TLRPC.User b2 = messagesController.b2(Long.valueOf(j));
        if (b2 != null) {
            an.i3(new ce2(this, b2, (byte) 16), 200L);
        }
        if (fv6Var.f(j) == null) {
            bk2 I0 = hk2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_channelParticipantAdmin.peer = tL_peerUser;
            tL_peerUser.user_id = b2.id;
            tL_channelParticipantAdmin.date = hk2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = mfe.h(hk2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            fv6Var.k(b2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            hk2Var.L0(I0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            hk2 hk2Var = this.a;
            fv6 fv6Var = hk2Var.N;
            ArrayList arrayList = hk2Var.I;
            if (fv6Var.f(j) == null) {
                bk2 I0 = hk2Var.I0();
                arrayList.add(tLObject);
                hk2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                hk2Var.L0(I0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}
