package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wg2 implements ah2 {
    public final hh2 a;

    public wg2(hh2 hh2Var) {
        this.a = hh2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        hh2 hh2Var = this.a;
        zj6 zj6Var = hh2Var.K;
        ArrayList arrayList = hh2Var.F;
        if (zj6Var.f(j) == null) {
            bh2 A0 = hh2Var.A0();
            arrayList.add(tLObject);
            hh2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new ng2(hh2Var, hh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            hh2Var.D0(A0);
        }
    }

    @Override
    public final void d(long j) {
        hh2 hh2Var = this.a;
        zj6 zj6Var = hh2Var.K;
        ArrayList arrayList = hh2Var.F;
        if (zj6Var.f(j) == null) {
            bh2 A0 = hh2Var.A0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantBanned.peer = tL_peerUser;
                tL_peerUser.user_id = j;
            } else {
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_channelParticipantBanned.peer = tL_peerChannel;
                tL_peerChannel.channel_id = -j;
            }
            tL_channelParticipantBanned.date = hh2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = aec.h(hh2Var.getAccountInstance().a).n;
            hh2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            hh2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new ng2(hh2Var, hh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            hh2Var.D0(A0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}
