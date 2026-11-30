package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zf2 implements dg2 {
    public final kg2 a;

    public zf2(kg2 kg2Var) {
        this.a = kg2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        kg2 kg2Var = this.a;
        ej6 ej6Var = kg2Var.K;
        ArrayList arrayList = kg2Var.F;
        if (ej6Var.f(j) == null) {
            eg2 z0 = kg2Var.z0();
            arrayList.add(tLObject);
            kg2Var.K.k(j, tLObject);
            Collections.sort(arrayList, new qf2(kg2Var, kg2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            kg2Var.C0(z0);
        }
    }

    @Override
    public final void d(long j) {
        kg2 kg2Var = this.a;
        ej6 ej6Var = kg2Var.K;
        ArrayList arrayList = kg2Var.F;
        if (ej6Var.f(j) == null) {
            eg2 z0 = kg2Var.z0();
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
            tL_channelParticipantBanned.date = kg2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = pdc.h(kg2Var.getAccountInstance().a).n;
            kg2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            kg2Var.K.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new qf2(kg2Var, kg2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            kg2Var.C0(z0);
        }
    }

    @Override
    public final void a(TLRPC.User user) {
    }

    @Override
    public final void b(long j) {
    }
}
