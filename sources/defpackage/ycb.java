package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
public final class ycb extends b06 {
    public int f;
    public final fdb g;

    public ycb(fdb fdbVar) {
        this.g = fdbVar;
        this.e = (byte) 15;
        this.f = -1;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2) {
        int i = ig9Var.f;
        if (i != 3 && i == ig9Var2.f) {
            fdb fdbVar = this.g;
            if (fdbVar.I1 == null) {
                return false;
            }
            int b = ig9Var.b();
            int b2 = ig9Var2.b();
            fdbVar.I1.documents.add(b2, fdbVar.I1.documents.remove(b));
            fdbVar.j1.j(b, b2);
            this.f = b2;
            return true;
        }
        return false;
    }

    @Override
    public final void q(ig9 ig9Var, int i) {
        fdb fdbVar = this.g;
        if (i == 0 && fdbVar.l1 != null && this.f > 0) {
            TLRPC.TL_stickers_changeStickerPosition tL_stickers_changeStickerPosition = new TLRPC.TL_stickers_changeStickerPosition();
            tL_stickers_changeStickerPosition.position = this.f;
            tL_stickers_changeStickerPosition.sticker = dy6.c0(fdbVar.l1, "").document;
            this.f = -1;
            fdbVar.l1 = null;
        } else if (i == 2) {
            fdbVar.l1 = ((ibb) ig9Var.a).getSticker();
        }
    }

    @Override
    public final void r(ig9 ig9Var) {
    }

    @Override
    public final void p(RecyclerView recyclerView, ig9 ig9Var, ig9 ig9Var2, int i, int i2, int i3) {
    }
}
