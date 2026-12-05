package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class wxc implements View.OnAttachStateChangeListener {
    public final fk5 a;
    public final TL_wallet.walletTransaction[] b;
    public final vxc c;
    public final int d;
    public final yjc e;
    public final xp7[] f;
    public final String[] h;
    public final boolean[] n;

    public wxc(fk5 fk5Var, TL_wallet.walletTransaction[] wallettransactionArr, vxc vxcVar, int i, yjc yjcVar, xp7[] xp7VarArr, String[] strArr, boolean[] zArr) {
        this.a = fk5Var;
        this.b = wallettransactionArr;
        this.c = vxcVar;
        this.d = i;
        this.e = yjcVar;
        this.f = xp7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        vxc vxcVar = this.c;
        if (vxcVar != null) {
            int i = this.d;
            rt7.f(i).b(vxcVar, rt7.e4);
            rt7.f(i).b(vxcVar, rt7.f4);
        }
        yjc yjcVar = this.e;
        if (yjcVar != null) {
            this.f[0].n(new hyb(yjcVar, this.h, this.n, (byte) 29));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        vxc vxcVar = this.c;
        if (vxcVar != null) {
            int i = this.d;
            rt7.f(i).n(vxcVar, rt7.e4);
            rt7.f(i).n(vxcVar, rt7.f4);
        }
    }
}
