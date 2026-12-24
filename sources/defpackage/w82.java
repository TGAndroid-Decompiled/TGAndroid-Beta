package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class w82 implements Runnable {
    public final byte a;
    public final l92 b;
    public final vl0 c;

    public w82(l92 l92Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = l92Var;
        this.c = vl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        l92 l92Var = this.b;
        switch (b) {
            case 0:
                ht9 ht9Var = l92Var.K;
                View K1 = ht9Var.K1(vl0Var);
                if (K1 instanceof yt9) {
                    ((yt9) K1).g(vl0Var, ht9Var.getMapDelegate());
                    return;
                } else {
                    ht9Var.g3.O(false);
                    return;
                }
            case 1:
                l92Var.K.h5(vl0Var, 0);
                return;
            case 2:
                l92Var.K.h5(vl0Var, 1);
                return;
            case 3:
                l92Var.K.h5(vl0Var, 2);
                return;
            case 4:
                l92Var.K.h5(vl0Var, 3);
                return;
            case 5:
                l92Var.K.g5(vl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                ht9 ht9Var2 = l92Var.K;
                ArrayList arrayList = ht9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                ht9Var2.f5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                ht9 ht9Var3 = l92Var.K;
                ArrayList arrayList2 = ht9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                ht9Var3.f5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                l92Var.K.g5(vl0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                l92Var.K.g5(vl0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
