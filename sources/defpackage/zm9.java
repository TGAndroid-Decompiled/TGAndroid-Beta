package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class zm9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final in9 e;

    public zm9(in9 in9Var, int i, int i2, int i3, int i4) {
        this.e = in9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock Q4;
        in9 in9Var = this.e;
        ArrayList arrayList = in9Var.t3;
        int i2 = this.a;
        xk0 xk0Var = (xk0) arrayList.get(i2);
        ArrayList arrayList2 = in9Var.t3;
        int i3 = this.b;
        xk0 xk0Var2 = (xk0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = xk0Var.b;
        TL_iv.PageBlock pageBlock2 = xk0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock Q42 = in9Var.Q4(xk0Var, this.c, i);
        if (i2 == i3) {
            Q4 = null;
        } else {
            Q4 = in9Var.Q4(xk0Var2, 0, i4);
        }
        if (Q42 != null) {
            xk0Var.b = Q42;
        }
        if (Q4 != null) {
            xk0Var2.b = Q4;
        }
        try {
            ArrayList<TL_iv.PageBlock> a3 = in9Var.a3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> C2 = in9Var.C2(i2, i3);
            ArrayList<TLRPC.Document> B2 = in9Var.B2(i2, i3);
            xk0Var.b = pageBlock;
            xk0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = a3;
            richMessage.photos = C2;
            richMessage.documents = B2;
            return richMessage;
        } catch (Throwable th) {
            xk0Var.b = pageBlock;
            xk0Var2.b = pageBlock2;
            throw th;
        }
    }
}
