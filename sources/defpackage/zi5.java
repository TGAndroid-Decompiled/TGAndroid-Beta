package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class zi5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final bj5 b;

    public zi5(bj5 bj5Var, FrameLayout frameLayout) {
        this.b = bj5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        bj5 bj5Var = this.b;
        yi1 yi1Var = bj5Var.A0;
        if (yi1Var == null) {
            yi1Var = (yi1) bj5Var.D0(bj5Var.a0);
            bj5Var.A0 = yi1Var;
        }
        yi1Var.f.setOnClickListener(new uf5(this, (byte) 7));
    }
}
