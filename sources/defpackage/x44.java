package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x44 extends xq {
    public final i54 c;

    public x44(i54 i54Var) {
        this.c = i54Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        i54 i54Var = this.c;
        rh5 rh5Var = i54Var.w1;
        v44 v44Var = i54Var.n1;
        fy fyVar = i54Var.p1;
        if (fyVar.getAdapter() != null && fyVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = v44Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (v44Var.c.length > 1) {
                    size = Math.min(rh5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = v44Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) v44Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return rh5Var.J;
    }
}
