package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class yk9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final hl9 e;

    public yk9(hl9 hl9Var, int i, int i2, int i3, int i4) {
        this.e = hl9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock M4;
        hl9 hl9Var = this.e;
        ArrayList arrayList = hl9Var.t3;
        int i2 = this.a;
        ml0 ml0Var = (ml0) arrayList.get(i2);
        ArrayList arrayList2 = hl9Var.t3;
        int i3 = this.b;
        ml0 ml0Var2 = (ml0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = ml0Var.b;
        TL_iv.PageBlock pageBlock2 = ml0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock M42 = hl9Var.M4(ml0Var, this.c, i);
        if (i2 == i3) {
            M4 = null;
        } else {
            M4 = hl9Var.M4(ml0Var2, 0, i4);
        }
        if (M42 != null) {
            ml0Var.b = M42;
        }
        if (M4 != null) {
            ml0Var2.b = M4;
        }
        try {
            ArrayList<TL_iv.PageBlock> W2 = hl9Var.W2(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> y2 = hl9Var.y2(i2, i3);
            ArrayList<TLRPC.Document> x2 = hl9Var.x2(i2, i3);
            ml0Var.b = pageBlock;
            ml0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = W2;
            richMessage.photos = y2;
            richMessage.documents = x2;
            return richMessage;
        } catch (Throwable th) {
            ml0Var.b = pageBlock;
            ml0Var2.b = pageBlock2;
            throw th;
        }
    }
}
