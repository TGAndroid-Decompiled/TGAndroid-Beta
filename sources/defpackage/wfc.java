package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class wfc extends rg9 {
    public final dgc a;

    public wfc(dgc dgcVar) {
        this.a = dgcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        rg9 rg9Var = this.a.E;
        if (rg9Var != null) {
            rg9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dgc dgcVar = this.a;
        cgc cgcVar = dgcVar.s;
        tfc tfcVar = dgcVar.n;
        rg9 rg9Var = dgcVar.E;
        if (rg9Var != null) {
            rg9Var.b(tfcVar, i, i2);
        }
        if (i2 > 0 && tfcVar.getAdapter() == cgcVar && dgcVar.K && !cgcVar.r && !cgcVar.s) {
            if (dgcVar.r.M0() >= ((cgcVar.x + 1) - ((cgcVar.w + 1) * 10)) - 1) {
                dgc dgcVar2 = cgcVar.y;
                if (dgcVar2.K && !cgcVar.r && !cgcVar.s) {
                    cgcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = cgcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(dgcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new rv9(cgcVar, (byte) 19));
                }
            }
        }
    }
}
