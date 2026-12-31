package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zf2 implements bg2 {
    public final ig2 a;

    public zf2(ig2 ig2Var) {
        this.a = ig2Var;
    }

    @Override
    public final void a(s8d s8dVar) {
        this.a.D0(s8dVar);
    }

    @Override
    public final void b(long j) {
        ig2 ig2Var = this.a;
        gg7 messagesController = ig2Var.getMessagesController();
        ArrayList arrayList = ig2Var.I;
        bm6 bm6Var = ig2Var.N;
        s8d b2 = messagesController.b2(Long.valueOf(j));
        if (b2 != null) {
            pm.i3(new sa2(this, b2, (byte) 16), 200L);
        }
        if (bm6Var.f(j) == null) {
            cg2 I0 = ig2Var.I0();
            TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
            ?? tLObject = new TLObject();
            tL_channelParticipantAdmin.peer = tLObject;
            tLObject.user_id = b2.id;
            tL_channelParticipantAdmin.date = ig2Var.getConnectionsManager().getCurrentTime();
            tL_channelParticipantAdmin.promoted_by = zhf.h(ig2Var.getAccountInstance().a).n;
            arrayList.add(tL_channelParticipantAdmin);
            bm6Var.k(b2.id, tL_channelParticipantAdmin);
            Collections.sort(arrayList, new wa((byte) 26));
            ig2Var.L0(I0);
        }
    }

    @Override
    public final void c(long j, TLObject tLObject) {
        if (tLObject != null) {
            ig2 ig2Var = this.a;
            bm6 bm6Var = ig2Var.N;
            ArrayList arrayList = ig2Var.I;
            if (bm6Var.f(j) == null) {
                cg2 I0 = ig2Var.I0();
                arrayList.add(tLObject);
                ig2Var.N.k(j, tLObject);
                Collections.sort(arrayList, new wa((byte) 26));
                ig2Var.L0(I0);
            }
        }
    }

    @Override
    public final void d(long j) {
    }
}
