package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class w8c extends na9 {
    public final e9c a;

    public w8c(e9c e9cVar) {
        this.a = e9cVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        na9 na9Var = this.a.E;
        if (na9Var != null) {
            na9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        e9c e9cVar = this.a;
        d9c d9cVar = e9cVar.s;
        t8c t8cVar = e9cVar.n;
        na9 na9Var = e9cVar.E;
        if (na9Var != null) {
            na9Var.b(t8cVar, i, i2);
        }
        if (i2 > 0 && t8cVar.getAdapter() == d9cVar && e9cVar.K && !d9cVar.r && !d9cVar.s) {
            if (e9cVar.r.M0() >= ((d9cVar.x + 1) - ((d9cVar.w + 1) * 10)) - 1) {
                e9c e9cVar2 = d9cVar.y;
                if (e9cVar2.K && !d9cVar.r && !d9cVar.s) {
                    d9cVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = d9cVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(e9cVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new qs9(d9cVar, (byte) 18));
                }
            }
        }
    }
}
