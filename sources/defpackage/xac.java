package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xac implements o9b {
    public final TLRPC.InputStickerSet a;
    public final cbc b;

    public xac(cbc cbcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = cbcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        cbc cbcVar = this.b;
        yb9 adapter = cbcVar.n.getAdapter();
        bbc bbcVar = cbcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == bbcVar) {
            while (i < bbcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) bbcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    bbcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        x9b x9bVar = cbcVar.w;
        ArrayList arrayList = x9bVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                x9bVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
