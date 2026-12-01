package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class yac extends oc9 {
    public final fbc a;

    public yac(fbc fbcVar) {
        this.a = fbcVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        oc9 oc9Var = this.a.E;
        if (oc9Var != null) {
            oc9Var.a(recyclerView, i);
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fbc fbcVar = this.a;
        ebc ebcVar = fbcVar.s;
        vac vacVar = fbcVar.n;
        oc9 oc9Var = fbcVar.E;
        if (oc9Var != null) {
            oc9Var.b(vacVar, i, i2);
        }
        if (i2 > 0 && vacVar.getAdapter() == ebcVar && fbcVar.K && !ebcVar.r && !ebcVar.s) {
            if (fbcVar.r.M0() >= ((ebcVar.x + 1) - ((ebcVar.w + 1) * 10)) - 1) {
                fbc fbcVar2 = ebcVar.y;
                if (fbcVar2.K && !ebcVar.r && !ebcVar.s) {
                    ebcVar.r = true;
                    TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
                    tL_messages_getOldFeaturedStickers.offset = ebcVar.n.size();
                    tL_messages_getOldFeaturedStickers.limit = 40;
                    ConnectionsManager.getInstance(fbcVar2.a).sendRequest(tL_messages_getOldFeaturedStickers, new ru9(ebcVar, (byte) 18));
                }
            }
        }
    }
}
