package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class za2 implements Runnable {
    public final byte a;
    public final ob2 b;
    public final mn0 c;

    public za2(ob2 ob2Var, mn0 mn0Var, byte b) {
        this.a = b;
        this.b = ob2Var;
        this.c = mn0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mn0 mn0Var = this.c;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                az9 az9Var = ob2Var.N;
                View L1 = az9Var.L1(mn0Var);
                if (L1 instanceof rz9) {
                    ((rz9) L1).h(mn0Var, az9Var.getMapDelegate());
                    return;
                } else {
                    az9Var.j3.O(false);
                    return;
                }
            case 1:
                ob2Var.N.i5(mn0Var, 0);
                return;
            case 2:
                ob2Var.N.i5(mn0Var, 1);
                return;
            case 3:
                ob2Var.N.i5(mn0Var, 2);
                return;
            case 4:
                ob2Var.N.i5(mn0Var, 3);
                return;
            case 5:
                ob2Var.N.h5(mn0Var, new TL_iv.pageBlockParagraph());
                return;
            case 6:
                az9 az9Var2 = ob2Var.N;
                ArrayList arrayList = az9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                az9Var2.g5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 7:
                az9 az9Var3 = ob2Var.N;
                ArrayList arrayList2 = az9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                az9Var3.g5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 8:
                ob2Var.N.h5(mn0Var, new TL_iv.pageBlockPreformatted());
                return;
            default:
                ob2Var.N.h5(mn0Var, new TL_iv.pageBlockFooter());
                return;
        }
    }
}
