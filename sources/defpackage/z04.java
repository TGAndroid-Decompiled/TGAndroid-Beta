package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class z04 extends yp {
    public final l14 c;

    public z04(l14 l14Var) {
        this.c = l14Var;
    }

    @Override
    public final int i(int i) {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet;
        l14 l14Var = this.c;
        ac5 ac5Var = l14Var.t1;
        x04 x04Var = l14Var.k1;
        ex exVar = l14Var.m1;
        if (exVar.getAdapter() != null && exVar.getAdapter().d(i) == 1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                ArrayList[] arrayListArr = x04Var.c;
                if (i2 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i2].size();
                if (x04Var.c.length > 1) {
                    size = Math.min(ac5Var.J << 1, size);
                }
                i3 += size + 2;
                if (i < i3) {
                    break;
                }
                i2++;
            }
            ArrayList arrayList = x04Var.b;
            if (arrayList != null && i2 < arrayList.size()) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) x04Var.b.get(i2);
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null && !stickerSet.emojis) {
                return 8;
            }
            return 5;
        }
        return ac5Var.J;
    }
}
