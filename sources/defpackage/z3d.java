package defpackage;

import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class z3d implements View.OnAttachStateChangeListener {
    public final zm5 a;
    public final TL_wallet.walletTransaction[] b;
    public final y3d c;
    public final int d;
    public final vpc e;
    public final ct7[] f;
    public final String[] h;
    public final boolean[] n;

    public z3d(zm5 zm5Var, TL_wallet.walletTransaction[] wallettransactionArr, y3d y3dVar, int i, vpc vpcVar, ct7[] ct7VarArr, String[] strArr, boolean[] zArr) {
        this.a = zm5Var;
        this.b = wallettransactionArr;
        this.c = y3dVar;
        this.d = i;
        this.e = vpcVar;
        this.f = ct7VarArr;
        this.h = strArr;
        this.n = zArr;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.a.a(this.b[0]);
        y3d y3dVar = this.c;
        if (y3dVar != null) {
            int i = this.d;
            xw7.f(i).b(y3dVar, xw7.h4);
            xw7.f(i).b(y3dVar, xw7.i4);
        }
        vpc vpcVar = this.e;
        if (vpcVar != null) {
            this.f[0].n(new ptc(vpcVar, this.h, this.n, (byte) 12));
        }
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        y3d y3dVar = this.c;
        if (y3dVar != null) {
            int i = this.d;
            xw7.f(i).n(y3dVar, xw7.h4);
            xw7.f(i).n(y3dVar, xw7.i4);
        }
    }
}
