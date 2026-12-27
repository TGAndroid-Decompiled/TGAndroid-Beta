package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wj2 implements ak2 {
    public final hk2 a;

    public wj2(hk2 hk2Var) {
        this.a = hk2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        hk2 hk2Var = this.a;
        fv6 fv6Var = hk2Var.N;
        ArrayList arrayList = hk2Var.I;
        if (fv6Var.f(j) == null) {
            bk2 I0 = hk2Var.I0();
            arrayList.add(tLObject);
            hk2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new nj2(hk2Var, hk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            hk2Var.L0(I0);
        }
    }

    @Override
    public final void d(long j) {
        hk2 hk2Var = this.a;
        fv6 fv6Var = hk2Var.N;
        ArrayList arrayList = hk2Var.I;
        if (fv6Var.f(j) == null) {
            bk2 I0 = hk2Var.I0();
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
            tL_channelParticipantBanned.date = hk2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = mfe.h(hk2Var.getAccountInstance().a).n;
            hk2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            hk2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new nj2(hk2Var, hk2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            hk2Var.L0(I0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}
