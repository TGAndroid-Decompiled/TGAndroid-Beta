package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class z69 extends g4a {
    public final b79 f2;
    public final w3a[] g2;
    public final c79 h2;

    public z69(c79 c79Var, c79 c79Var2, Activity activity, Integer num, b79 b79Var, w3a[] w3aVarArr) {
        super(c79Var2, activity, false, num, 2, null);
        this.h2 = c79Var;
        this.f2 = b79Var;
        this.g2 = w3aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            c79 c79Var = this.h2;
            i = ((e) c79Var).currentAccount;
            iu6 d0 = iu6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            w3a w3aVar = this.g2[0];
            if (w3aVar != null) {
                c79Var.n = null;
                w3aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(p3a p3aVar, l79 l79Var) {
        int i;
        c79 c79Var = this.h2;
        i = ((e) c79Var).currentAccount;
        iu6.d0(i).d2(l79Var.f);
        this.f2.a(true);
        w3a w3aVar = this.g2[0];
        if (w3aVar != null) {
            c79Var.n = null;
            w3aVar.dismiss();
        }
    }
}
