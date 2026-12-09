package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class vyc implements View.OnAttachStateChangeListener {
    public final pl5 a;
    public final TL_wallet.walletTransaction[] b;
    public final uyc c;
    public final int d;
    public final zkc e;
    public final lr7[] f;
    public final String[] h;
    public final boolean[] n;

    public vyc(pl5 pl5Var, TL_wallet.walletTransaction[] wallettransactionArr, uyc uycVar, int i, zkc zkcVar, lr7[] lr7VarArr, String[] strArr, boolean[] zArr) {
        this.a = pl5Var;
        this.b = wallettransactionArr;
        this.c = uycVar;
        this.d = i;
        this.e = zkcVar;
        this.f = lr7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        uyc uycVar = this.c;
        if (uycVar != null) {
            int i = this.d;
            dv7.f(i).b(uycVar, dv7.e4);
            dv7.f(i).b(uycVar, dv7.f4);
        }
        zkc zkcVar = this.e;
        if (zkcVar != null) {
            this.f[0].n(new izb(zkcVar, this.h, this.n, (byte) 29));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        uyc uycVar = this.c;
        if (uycVar != null) {
            int i = this.d;
            dv7.f(i).n(uycVar, dv7.e4);
            dv7.f(i).n(uycVar, dv7.f4);
        }
    }
}
