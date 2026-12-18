package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class xoc extends sn9 {
    public final epc a;

    public xoc(epc epcVar) {
        this.a = epcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        sn9 sn9Var = this.a.H;
        if (sn9Var != null) {
            sn9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        epc epcVar = this.a;
        dpc dpcVar = epcVar.s;
        uoc uocVar = epcVar.n;
        sn9 sn9Var = epcVar.H;
        if (sn9Var != null) {
            sn9Var.b(uocVar, i, i2);
        }
        if (i2 > 0 && uocVar.getAdapter() == dpcVar && epcVar.N && !dpcVar.r && !dpcVar.s) {
            if (epcVar.r.M0() >= ((dpcVar.x + 1) - ((dpcVar.w + 1) * 10)) - 1) {
                epc epcVar2 = dpcVar.y;
                if (epcVar2.N && !dpcVar.r && !dpcVar.s) {
                    dpcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = dpcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(epcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new u2a(dpcVar, (byte) 19));
                }
            }
        }
    }
}
