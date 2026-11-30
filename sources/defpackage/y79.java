package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class y79 extends f5a {
    public final a89 f2;
    public final v4a[] g2;
    public final b89 h2;

    public y79(b89 b89Var, b89 b89Var2, Activity activity, Integer num, a89 a89Var, v4a[] v4aVarArr) {
        super(b89Var2, activity, false, num, 2, null);
        this.h2 = b89Var;
        this.f2 = a89Var;
        this.g2 = v4aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            b89 b89Var = this.h2;
            i = ((e) b89Var).currentAccount;
            qu6 d0 = qu6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            v4a v4aVar = this.g2[0];
            if (v4aVar != null) {
                b89Var.n = null;
                v4aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(o4a o4aVar, k89 k89Var) {
        int i;
        b89 b89Var = this.h2;
        i = ((e) b89Var).currentAccount;
        qu6.d0(i).d2(k89Var.f);
        this.f2.a(true);
        v4a v4aVar = this.g2[0];
        if (v4aVar != null) {
            b89Var.n = null;
            v4aVar.dismiss();
        }
    }
}
