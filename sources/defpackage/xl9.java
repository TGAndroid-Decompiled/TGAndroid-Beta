package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class xl9 extends pja {
    public final zl9 i2;
    public final gja[] j2;
    public final am9 k2;

    public xl9(am9 am9Var, am9 am9Var2, Activity activity, Integer num, zl9 zl9Var, gja[] gjaVarArr) {
        super(am9Var2, activity, false, num, 2, null);
        this.k2 = am9Var;
        this.i2 = zl9Var;
        this.j2 = gjaVarArr;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            am9 am9Var = this.k2;
            i = ((e) am9Var).currentAccount;
            q57 e0 = q57.e0(i);
            e0.e2("animated_" + l);
            this.i2.a(true);
            gja gjaVar = this.j2[0];
            if (gjaVar != null) {
                am9Var.n = null;
                gjaVar.dismiss();
            }
        }
    }

    @Override
    public final void p(zia ziaVar, jm9 jm9Var) {
        int i;
        am9 am9Var = this.k2;
        i = ((e) am9Var).currentAccount;
        q57.e0(i).e2(jm9Var.f);
        this.i2.a(true);
        gja gjaVar = this.j2[0];
        if (gjaVar != null) {
            am9Var.n = null;
            gjaVar.dismiss();
        }
    }
}
