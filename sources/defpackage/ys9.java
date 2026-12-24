package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ys9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final ht9 e;

    public ys9(ht9 ht9Var, int i, int i2, int i3, int i4) {
        this.e = ht9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock S4;
        ht9 ht9Var = this.e;
        ArrayList arrayList = ht9Var.t3;
        int i2 = this.a;
        vl0 vl0Var = (vl0) arrayList.get(i2);
        ArrayList arrayList2 = ht9Var.t3;
        int i3 = this.b;
        vl0 vl0Var2 = (vl0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = vl0Var.b;
        TL_iv.PageBlock pageBlock2 = vl0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock S42 = ht9Var.S4(vl0Var, this.c, i);
        if (i2 == i3) {
            S4 = null;
        } else {
            S4 = ht9Var.S4(vl0Var2, 0, i4);
        }
        if (S42 != null) {
            vl0Var.b = S42;
        }
        if (S4 != null) {
            vl0Var2.b = S4;
        }
        try {
            ArrayList<TL_iv.PageBlock> c3 = ht9Var.c3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> E2 = ht9Var.E2(i2, i3);
            ArrayList<TLRPC.Document> D2 = ht9Var.D2(i2, i3);
            vl0Var.b = pageBlock;
            vl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = c3;
            richMessage.photos = E2;
            richMessage.documents = D2;
            return richMessage;
        } catch (Throwable th) {
            vl0Var.b = pageBlock;
            vl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
