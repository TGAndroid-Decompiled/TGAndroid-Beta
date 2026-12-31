package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class xf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final zf5 b;

    public xf5(zf5 zf5Var, FrameLayout frameLayout) {
        this.b = zf5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        zf5 zf5Var = this.b;
        ni1 ni1Var = zf5Var.D0;
        if (ni1Var == null) {
            ni1Var = (ni1) zf5Var.K0(zf5Var.d0);
            zf5Var.D0 = ni1Var;
        }
        ni1Var.f.setOnClickListener(new c15(this, (byte) 9));
    }
}
