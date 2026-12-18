package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class zv9 implements Runnable {
    public final byte a;
    public final tw9 b;
    public final mm0 c;

    public zv9(tw9 tw9Var, mm0 mm0Var, byte b) {
        this.a = b;
        this.b = tw9Var;
        this.c = mm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mm0 mm0Var = this.c;
        tw9 tw9Var = this.b;
        switch (b) {
            case 0:
                View J1 = tw9Var.T.J1(mm0Var);
                boolean z = J1 instanceof bz9;
                ky9 ky9Var = tw9Var.T;
                if (z) {
                    ((bz9) J1).g(mm0Var, ky9Var.getMapDelegate());
                    return;
                } else {
                    ky9Var.k3.O(false);
                    return;
                }
            case 1:
                ky9 ky9Var2 = tw9Var.T;
                ArrayList arrayList = ky9.E4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                ky9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                tw9Var.T.f5(mm0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                tw9Var.T.f5(mm0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                tw9Var.T.f5(mm0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                ky9 ky9Var3 = tw9Var.T;
                ArrayList arrayList2 = ky9.E4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                ky9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                tw9Var.T.g5(mm0Var, 0);
                return;
            case 7:
                tw9Var.T.g5(mm0Var, 1);
                return;
            case 8:
                tw9Var.T.g5(mm0Var, 2);
                return;
            default:
                tw9Var.T.g5(mm0Var, 3);
                return;
        }
    }
}
