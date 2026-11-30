package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zw2 extends qa9 {
    public final ArrayList c;
    public final cx2 d;

    public zw2(cx2 cx2Var, ArrayList arrayList) {
        this.d = cx2Var;
        this.c = arrayList;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        bx2 bx2Var = (bx2) ub9Var.a;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) this.c.get(i);
        de0 de0Var = bx2Var.a;
        bx2Var.d = stickerSetCovered;
        boolean z = stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered;
        xpa xpaVar = bx2Var.b;
        if (z) {
            xpaVar.l(xd6.M0(2131748008, null), false);
            de0Var.setImageResource(2131232052);
            return;
        }
        xpaVar.l(stickerSetCovered.set.title, false);
        TLRPC.Document document = stickerSetCovered.cover;
        if (document != null) {
            TLRPC.PhotoSize x = zc4.x(document.thumbs, 90, false, null, false);
            dkb f = yp3.f(stickerSetCovered.cover, xrb.a7, 1.0f, bx2Var.c);
            TLRPC.Document document2 = stickerSetCovered.cover;
            if (f != null) {
                if (x != null) {
                    de0Var.o(mp5.c(x, document2), null, "webp", f, stickerSetCovered);
                    return;
                } else {
                    de0Var.o(mp5.b(document2), null, "webp", f, stickerSetCovered);
                    return;
                }
            }
            de0Var.o(mp5.c(x, document2), null, "webp", null, stickerSetCovered);
            return;
        }
        de0Var.k(null, null, null, null, null, 0);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        bx2 bx2Var = new bx2(viewGroup.getContext(), this.d.c0);
        bx2Var.setLayoutParams(new gb9(-2, hl.M(48.0f)));
        return new ub9(bx2Var);
    }
}
