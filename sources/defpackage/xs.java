package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xs implements gcb {
    public final View a;
    public final TLRPC.StickerSetCovered b;
    public final zs c;

    public xs(zs zsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = zsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override
    public final void a() {
        u29 u29Var = ((ws) this.a).f;
        if (u29Var != null) {
            u29Var.a(true, true);
        }
        qm6 qm6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        qm6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}
