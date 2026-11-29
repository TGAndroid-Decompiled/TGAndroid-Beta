package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class y8c implements n7b {
    public final TLRPC.InputStickerSet a;
    public final e9c b;

    public y8c(e9c e9cVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = e9cVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        e9c e9cVar = this.b;
        aa9 adapter = e9cVar.n.getAdapter();
        d9c d9cVar = e9cVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == d9cVar) {
            while (i < d9cVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) d9cVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    d9cVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        w7b w7bVar = e9cVar.w;
        ArrayList arrayList = w7bVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                w7bVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
