package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yf2 implements bg2 {
    public final ig2 a;

    public yf2(ig2 ig2Var) {
        this.a = ig2Var;
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        ig2 ig2Var = this.a;
        bm6 bm6Var = ig2Var.N;
        ArrayList arrayList = ig2Var.I;
        if (bm6Var.f(j) == null) {
            cg2 I0 = ig2Var.I0();
            arrayList.add(tLObject);
            ig2Var.N.k(j, tLObject);
            Collections.sort(arrayList, new of2(ig2Var, ig2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ig2Var.L0(I0);
        }
    }

    @Override
    public final void d(long j) {
        ig2 ig2Var = this.a;
        bm6 bm6Var = ig2Var.N;
        ArrayList arrayList = ig2Var.I;
        if (bm6Var.f(j) == null) {
            cg2 I0 = ig2Var.I0();
            TLRPC.TL_channelParticipantBanned tL_channelParticipantBanned = new TLRPC.TL_channelParticipantBanned();
            if (j > 0) {
                ?? tLObject = new TLObject();
                tL_channelParticipantBanned.peer = tLObject;
                tLObject.user_id = j;
            } else {
                ?? tLObject2 = new TLObject();
                tL_channelParticipantBanned.peer = tLObject2;
                tLObject2.channel_id = -j;
            }
            tL_channelParticipantBanned.date = ig2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantBanned.kicked_by = zhf.h(ig2Var.getAccountInstance().a).n;
            ig2Var.r.kicked_count++;
            arrayList.add(tL_channelParticipantBanned);
            ig2Var.N.k(j, tL_channelParticipantBanned);
            Collections.sort(arrayList, new of2(ig2Var, ig2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
            ig2Var.L0(I0);
        }
    }

    @Override
    public final void a(s8d s8dVar) {
    }

    @Override
    public final void b(long j) {
    }
}
