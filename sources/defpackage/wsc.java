package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class wsc implements View.OnAttachStateChangeListener {
    public final ah5 a;
    public final TL_wallet.walletTransaction[] b;
    public final vsc c;
    public final int d;
    public final zec e;
    public final um7[] f;
    public final String[] h;
    public final boolean[] n;

    public wsc(ah5 ah5Var, TL_wallet.walletTransaction[] wallettransactionArr, vsc vscVar, int i, zec zecVar, um7[] um7VarArr, String[] strArr, boolean[] zArr) {
        this.a = ah5Var;
        this.b = wallettransactionArr;
        this.c = vscVar;
        this.d = i;
        this.e = zecVar;
        this.f = um7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        vsc vscVar = this.c;
        if (vscVar != null) {
            int i = this.d;
            ep7.f(i).b(vscVar, ep7.d4);
            ep7.f(i).b(vscVar, ep7.e4);
        }
        zec zecVar = this.e;
        if (zecVar != null) {
            this.f[0].n(new nvb(zecVar, this.h, this.n, (byte) 27));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        vsc vscVar = this.c;
        if (vscVar != null) {
            int i = this.d;
            ep7.f(i).n(vscVar, ep7.d4);
            ep7.f(i).n(vscVar, ep7.e4);
        }
    }
}
