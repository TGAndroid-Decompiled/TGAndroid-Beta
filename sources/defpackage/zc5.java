package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class zc5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final bd5 b;

    public zc5(bd5 bd5Var, FrameLayout frameLayout) {
        this.b = bd5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        bd5 bd5Var = this.b;
        rh1 rh1Var = bd5Var.A0;
        if (rh1Var == null) {
            rh1Var = (rh1) bd5Var.B0(bd5Var.a0);
            bd5Var.A0 = rh1Var;
        }
        rh1Var.f.setOnClickListener(new qb5(this, (byte) 4));
    }
}
