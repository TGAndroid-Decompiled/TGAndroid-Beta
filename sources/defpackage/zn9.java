package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class zn9 implements Runnable {
    public final byte a;
    public final so9 b;
    public final vl0 c;

    public zn9(so9 so9Var, vl0 vl0Var, byte b) {
        this.a = b;
        this.b = so9Var;
        this.c = vl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vl0 vl0Var = this.c;
        so9 so9Var = this.b;
        switch (b) {
            case 0:
                View J1 = so9Var.Q.J1(vl0Var);
                boolean z = J1 instanceof ar9;
                jq9 jq9Var = so9Var.Q;
                if (z) {
                    ((ar9) J1).g(vl0Var, jq9Var.getMapDelegate());
                    return;
                } else {
                    jq9Var.h3.O(false);
                    return;
                }
            case 1:
                jq9 jq9Var2 = so9Var.Q;
                ArrayList arrayList = jq9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                jq9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                return;
            case 2:
                so9Var.Q.f5(vl0Var, new TL_iv.pageBlockPreformatted());
                return;
            case 3:
                so9Var.Q.f5(vl0Var, new TL_iv.pageBlockFooter());
                return;
            case 4:
                so9Var.Q.f5(vl0Var, new TL_iv.pageBlockParagraph());
                return;
            case 5:
                jq9 jq9Var3 = so9Var.Q;
                ArrayList arrayList2 = jq9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                jq9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                return;
            case 6:
                so9Var.Q.g5(vl0Var, 0);
                return;
            case 7:
                so9Var.Q.g5(vl0Var, 1);
                return;
            case 8:
                so9Var.Q.g5(vl0Var, 2);
                return;
            default:
                so9Var.Q.g5(vl0Var, 3);
                return;
        }
    }
}
