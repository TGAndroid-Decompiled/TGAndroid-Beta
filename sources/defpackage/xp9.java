package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class xp9 implements Runnable {
    public final byte a;
    public final qq9 b;
    public final nm0 c;

    public xp9(qq9 qq9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = qq9Var;
        this.c = nm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        qq9 qq9Var = this.b;
        switch (b) {
            case 0:
                View L1 = qq9Var.T.L1(nm0Var);
                boolean z = L1 instanceof ws9;
                fs9 fs9Var = qq9Var.T;
                if (z) {
                    ((ws9) L1).g(nm0Var, fs9Var.getMapDelegate());
                    return;
                } else {
                    fs9Var.j3.O(false);
                    return;
                }
            case 1:
                fs9 fs9Var2 = qq9Var.T;
                ArrayList arrayList = fs9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                fs9Var2.g5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                qq9Var.T.h5(nm0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                qq9Var.T.h5(nm0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                qq9Var.T.h5(nm0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                fs9 fs9Var3 = qq9Var.T;
                ArrayList arrayList2 = fs9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                fs9Var3.g5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                qq9Var.T.i5(nm0Var, 0);
                return;
            case 7:
                qq9Var.T.i5(nm0Var, 1);
                return;
            case 8:
                qq9Var.T.i5(nm0Var, 2);
                return;
            default:
                qq9Var.T.i5(nm0Var, 3);
                return;
        }
    }
}
