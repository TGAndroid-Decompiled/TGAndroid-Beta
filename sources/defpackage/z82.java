package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class z82 implements Runnable {
    public final byte a;
    public final o92 b;
    public final ql0 c;

    public z82(o92 o92Var, ql0 ql0Var, byte b) {
        this.a = b;
        this.b = o92Var;
        this.c = ql0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ql0 ql0Var = this.c;
        o92 o92Var = this.b;
        switch (b) {
            case 0:
                op9 op9Var = o92Var.K;
                View J1 = op9Var.J1(ql0Var);
                if (J1 instanceof fq9) {
                    ((fq9) J1).g(ql0Var, op9Var.getMapDelegate());
                    return;
                } else {
                    op9Var.h3.O(false);
                    return;
                }
            case 1:
                o92Var.K.g5(ql0Var, 0);
                return;
            case 2:
                o92Var.K.g5(ql0Var, 1);
                return;
            case 3:
                o92Var.K.g5(ql0Var, 2);
                return;
            case 4:
                o92Var.K.g5(ql0Var, 3);
                return;
            case 5:
                o92Var.K.f5(ql0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                op9 op9Var2 = o92Var.K;
                ArrayList arrayList = op9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                op9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                op9 op9Var3 = o92Var.K;
                ArrayList arrayList2 = op9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                op9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                o92Var.K.f5(ql0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                o92Var.K.f5(ql0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
