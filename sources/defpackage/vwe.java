package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class vwe implements View.OnAttachStateChangeListener {
    public final es5 a;
    public final TL_wallet.walletTransaction[] b;
    public final uwe c;
    public final int d;
    public final jhe e;
    public final lz7[] f;
    public final String[] h;
    public final boolean[] n;

    public vwe(es5 es5Var, TL_wallet.walletTransaction[] wallettransactionArr, uwe uweVar, int i, jhe jheVar, lz7[] lz7VarArr, String[] strArr, boolean[] zArr) {
        this.a = es5Var;
        this.b = wallettransactionArr;
        this.c = uweVar;
        this.d = i;
        this.e = jheVar;
        this.f = lz7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        uwe uweVar = this.c;
        if (uweVar != null) {
            int i = this.d;
            e38.f(i).b(uweVar, e38.i4);
            e38.f(i).b(uweVar, e38.j4);
        }
        jhe jheVar = this.e;
        if (jheVar != null) {
            this.f[0].m(new yle(jheVar, this.h, this.n, (byte) 13));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        uwe uweVar = this.c;
        if (uweVar != null) {
            int i = this.d;
            e38.f(i).n(uweVar, e38.i4);
            e38.f(i).n(uweVar, e38.j4);
        }
    }
}
