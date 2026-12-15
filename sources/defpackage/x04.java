package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x04 extends yp {
    public final j14 c;

    public x04(j14 j14Var) {
        this.c = j14Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        j14 j14Var = this.c;
        yb5 yb5Var = j14Var.t1;
        v04 v04Var = j14Var.k1;
        ex exVar = j14Var.m1;
        if (exVar.getAdapter() != null && exVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = v04Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (v04Var.c.length > 1) {
                    size = Math.min(yb5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = v04Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) v04Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return yb5Var.J;
    }
}
