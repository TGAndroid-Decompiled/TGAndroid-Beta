package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class wr9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final fs9 e;

    public wr9(fs9 fs9Var, int i, int i2, int i3, int i4) {
        this.e = fs9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final qoc a() {
        int i;
        TL_iv.PageBlock T4;
        fs9 fs9Var = this.e;
        ArrayList arrayList = fs9Var.w3;
        int i2 = this.a;
        nm0 nm0Var = (nm0) arrayList.get(i2);
        ArrayList arrayList2 = fs9Var.w3;
        int i3 = this.b;
        nm0 nm0Var2 = (nm0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = nm0Var.b;
        TL_iv.PageBlock pageBlock2 = nm0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock T42 = fs9Var.T4(nm0Var, this.c, i);
        if (i2 == i3) {
            T4 = null;
        } else {
            T4 = fs9Var.T4(nm0Var2, 0, i4);
        }
        if (T42 != null) {
            nm0Var.b = T42;
        }
        if (T4 != null) {
            nm0Var2.b = T4;
        }
        try {
            ArrayList<TL_iv.PageBlock> d3 = fs9Var.d3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> F2 = fs9Var.F2(i2, i3);
            ArrayList<TLRPC.Document> E2 = fs9Var.E2(i2, i3);
            nm0Var.b = pageBlock;
            nm0Var2.b = pageBlock2;
            qoc qocVar = new qoc();
            qocVar.blocks = d3;
            qocVar.photos = F2;
            qocVar.documents = E2;
            return qocVar;
        } catch (Throwable th) {
            nm0Var.b = pageBlock;
            nm0Var2.b = pageBlock2;
            throw th;
        }
    }
}
