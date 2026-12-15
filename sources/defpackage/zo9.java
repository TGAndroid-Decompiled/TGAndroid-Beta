package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class zo9 implements Runnable {
    public final byte a;
    public final tp9 b;
    public final wl0 c;

    public zo9(tp9 tp9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = tp9Var;
        this.c = wl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        tp9 tp9Var = this.b;
        switch (b) {
            case 0:
                View J1 = tp9Var.Q.J1(wl0Var);
                boolean z = J1 instanceof as9;
                jr9 jr9Var = tp9Var.Q;
                if (z) {
                    ((as9) J1).g(wl0Var, jr9Var.getMapDelegate());
                    return;
                } else {
                    jr9Var.h3.O(false);
                    return;
                }
            case 1:
                jr9 jr9Var2 = tp9Var.Q;
                ArrayList arrayList = jr9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                jr9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                tp9Var.Q.f5(wl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                jr9 jr9Var3 = tp9Var.Q;
                ArrayList arrayList2 = jr9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                jr9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                tp9Var.Q.g5(wl0Var, 0);
                return;
            case 7:
                tp9Var.Q.g5(wl0Var, 1);
                return;
            case 8:
                tp9Var.Q.g5(wl0Var, 2);
                return;
            default:
                tp9Var.Q.g5(wl0Var, 3);
                return;
        }
    }
}
