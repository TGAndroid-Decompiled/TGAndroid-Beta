package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_getOldFeaturedStickers;
public final class wic extends si9 {
    public final djc a;

    public wic(djc djcVar) {
        this.a = djcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        si9 si9Var = this.a.E;
        if (si9Var != null) {
            si9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        djc djcVar = this.a;
        cjc cjcVar = djcVar.s;
        tic ticVar = djcVar.n;
        si9 si9Var = djcVar.E;
        if (si9Var != null) {
            si9Var.b(ticVar, i, i2);
        }
        if (i2 > 0 && ticVar.getAdapter() == cjcVar && djcVar.K && !cjcVar.r && !cjcVar.s) {
            if (djcVar.r.M0() >= ((cjcVar.x + 1) - ((cjcVar.w + 1) * 10)) - 1) {
                djc djcVar2 = cjcVar.y;
                if (djcVar2.K && !cjcVar.r && !cjcVar.s) {
                    cjcVar.r = true;
                    TLMethod_messages_getOldFeaturedStickers tLMethod_messages_getOldFeaturedStickers = new TLMethod_messages_getOldFeaturedStickers();
                    tLMethod_messages_getOldFeaturedStickers.offset = cjcVar.n.size();
                    tLMethod_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(djcVar2.a).sendRequest(tLMethod_messages_getOldFeaturedStickers, new mca(cjcVar, (byte) 17));
                }
            }
        }
    }
}
