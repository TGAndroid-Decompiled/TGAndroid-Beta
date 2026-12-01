package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class y89 extends e6a {
    public final a99 f2;
    public final u5a[] g2;
    public final b99 h2;

    public y89(b99 b99Var, b99 b99Var2, Activity activity, Integer num, a99 a99Var, u5a[] u5aVarArr) {
        super(b99Var2, activity, false, num, 2, null);
        this.h2 = b99Var;
        this.f2 = a99Var;
        this.g2 = u5aVarArr;
    }

    @Override
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            b99 b99Var = this.h2;
            i = ((e) b99Var).currentAccount;
            nv6 d0 = nv6.d0(i);
            d0.d2("animated_" + l);
            this.f2.a(true);
            u5a u5aVar = this.g2[0];
            if (u5aVar != null) {
                b99Var.n = null;
                u5aVar.dismiss();
            }
        }
    }

    @Override
    public final void q(n5a n5aVar, k99 k99Var) {
        int i;
        b99 b99Var = this.h2;
        i = ((e) b99Var).currentAccount;
        nv6.d0(i).d2(k99Var.f);
        this.f2.a(true);
        u5a u5aVar = this.g2[0];
        if (u5aVar != null) {
            b99Var.n = null;
            u5aVar.dismiss();
        }
    }
}
