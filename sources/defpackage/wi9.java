package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class wi9 implements Runnable {
    public final byte a;
    public final qj9 b;
    public final ml0 c;

    public wi9(qj9 qj9Var, ml0 ml0Var, byte b) {
        this.a = b;
        this.b = qj9Var;
        this.c = ml0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ml0 ml0Var = this.c;
        qj9 qj9Var = this.b;
        switch (b) {
            case 0:
                View E1 = qj9Var.Q.E1(ml0Var);
                boolean z = E1 instanceof yl9;
                hl9 hl9Var = qj9Var.Q;
                if (z) {
                    ((yl9) E1).g(ml0Var, hl9Var.getMapDelegate());
                    return;
                } else {
                    hl9Var.g3.O(false);
                    return;
                }
            case 1:
                hl9 hl9Var2 = qj9Var.Q;
                ArrayList arrayList = hl9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                hl9Var2.Z4(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                qj9Var.Q.a5(ml0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                hl9 hl9Var3 = qj9Var.Q;
                ArrayList arrayList2 = hl9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                hl9Var3.Z4(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                qj9Var.Q.b5(ml0Var, 0);
                return;
            case 7:
                qj9Var.Q.b5(ml0Var, 1);
                return;
            case 8:
                qj9Var.Q.b5(ml0Var, 2);
                return;
            default:
                qj9Var.Q.b5(ml0Var, 3);
                return;
        }
    }
}
