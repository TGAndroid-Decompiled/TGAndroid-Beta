package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class xk9 implements Runnable {
    public final byte a;
    public final ql9 b;
    public final xk0 c;

    public xk9(ql9 ql9Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = ql9Var;
        this.c = xk0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        ql9 ql9Var = this.b;
        switch (b) {
            case 0:
                View I1 = ql9Var.Q.I1(xk0Var);
                boolean z = I1 instanceof yn9;
                hn9 hn9Var = ql9Var.Q;
                if (z) {
                    ((yn9) I1).g(xk0Var, hn9Var.getMapDelegate());
                    return;
                } else {
                    hn9Var.g3.O(false);
                    return;
                }
            case 1:
                hn9 hn9Var2 = ql9Var.Q;
                ArrayList arrayList = hn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                hn9Var2.d5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                ql9Var.Q.e5(xk0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                hn9 hn9Var3 = ql9Var.Q;
                ArrayList arrayList2 = hn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                hn9Var3.d5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                ql9Var.Q.f5(xk0Var, 0);
                return;
            case 7:
                ql9Var.Q.f5(xk0Var, 1);
                return;
            case 8:
                ql9Var.Q.f5(xk0Var, 2);
                return;
            default:
                ql9Var.Q.f5(xk0Var, 3);
                return;
        }
    }
}
