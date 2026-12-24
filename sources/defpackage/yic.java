package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yic implements lgb {
    public final TLRPC.InputStickerSet a;
    public final djc b;

    public yic(djc djcVar, TLRPC.InputStickerSet inputStickerSet) {
        this.b = djcVar;
        this.a = inputStickerSet;
    }

    @Override
    public final void a() {
        djc djcVar = this.b;
        gi9 adapter = djcVar.n.getAdapter();
        cjc cjcVar = djcVar.s;
        TLRPC.InputStickerSet inputStickerSet = this.a;
        int i = 0;
        if (adapter == cjcVar) {
            while (i < cjcVar.e.size()) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) cjcVar.e.get(i);
                if (stickerSetCovered.set.id == inputStickerSet.id) {
                    cjcVar.F(stickerSetCovered, null);
                    return;
                }
                i++;
            }
            return;
        }
        ugb ugbVar = djcVar.w;
        ArrayList arrayList = ugbVar.F;
        while (i < arrayList.size()) {
            TLRPC.StickerSetCovered stickerSetCovered2 = (TLRPC.StickerSetCovered) arrayList.get(i);
            if (stickerSetCovered2.set.id == inputStickerSet.id) {
                ugbVar.F(stickerSetCovered2, null);
                return;
            }
            i++;
        }
    }
}
