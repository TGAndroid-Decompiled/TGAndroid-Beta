package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class xq9 implements Runnable {
    public final byte a;
    public final sr9 b;
    public final vl0 c;

    public xq9(sr9 sr9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = sr9Var;
        this.c = vl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        sr9 sr9Var = this.b;
        switch (b) {
            case 0:
                View K1 = sr9Var.Q.K1(vl0Var);
                boolean z = K1 instanceof yt9;
                ht9 ht9Var = sr9Var.Q;
                if (z) {
                    ((yt9) K1).g(vl0Var, ht9Var.getMapDelegate());
                    return;
                } else {
                    ht9Var.g3.O(false);
                    return;
                }
            case 1:
                ht9 ht9Var2 = sr9Var.Q;
                ArrayList arrayList = ht9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                ht9Var2.f5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                sr9Var.Q.g5(vl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                ht9 ht9Var3 = sr9Var.Q;
                ArrayList arrayList2 = ht9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                ht9Var3.f5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                sr9Var.Q.h5(vl0Var, 0);
                return;
            case 7:
                sr9Var.Q.h5(vl0Var, 1);
                return;
            case 8:
                sr9Var.Q.h5(vl0Var, 2);
                return;
            default:
                sr9Var.Q.h5(vl0Var, 3);
                return;
        }
    }
}
