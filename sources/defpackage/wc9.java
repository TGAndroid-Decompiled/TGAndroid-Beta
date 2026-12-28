package defpackage;

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class wc9 extends v9a {
    public final yc9 i2;
    public final m9a[] j2;
    public final zc9 k2;

    public wc9(zc9 zc9Var, zc9 zc9Var2, Activity activity, Integer num, yc9 yc9Var, m9a[] m9aVarArr) {
        super(zc9Var2, activity, false, num, 2, null);
        this.k2 = zc9Var;
        this.i2 = yc9Var;
        this.j2 = m9aVarArr;
    }

    @Override
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            zc9 zc9Var = this.k2;
            i = ((e) zc9Var).currentAccount;
            sy6 e0 = sy6.e0(i);
            e0.e2("animated_" + l);
            this.i2.a(true);
            m9a m9aVar = this.j2[0];
            if (m9aVar != null) {
                zc9Var.n = null;
                m9aVar.dismiss();
            }
        }
    }

    @Override
    public final void p(f9a f9aVar, id9 id9Var) {
        int i;
        zc9 zc9Var = this.k2;
        i = ((e) zc9Var).currentAccount;
        sy6.e0(i).e2(id9Var.f);
        this.i2.a(true);
        m9a m9aVar = this.j2[0];
        if (m9aVar != null) {
            zc9Var.n = null;
            m9aVar.dismiss();
        }
    }
}
