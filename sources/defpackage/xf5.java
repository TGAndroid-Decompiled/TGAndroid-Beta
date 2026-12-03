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
        ri1 ri1Var = zf5Var.A0;
        if (ri1Var == null) {
            ri1Var = (ri1) zf5Var.C0(zf5Var.a0);
            zf5Var.A0 = ri1Var;
        }
        ri1Var.f.setOnClickListener(new oe5(this, (byte) 4));
    }
}
