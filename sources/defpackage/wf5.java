package defpackage;

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
public final class wf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final FrameLayout a;
    public final yf5 b;

    public wf5(yf5 yf5Var, FrameLayout frameLayout) {
        this.b = yf5Var;
        this.a = frameLayout;
    }

    @Override
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        yf5 yf5Var = this.b;
        qi1 qi1Var = yf5Var.A0;
        if (qi1Var == null) {
            qi1Var = (qi1) yf5Var.C0(yf5Var.a0);
            yf5Var.A0 = qi1Var;
        }
        qi1Var.f.setOnClickListener(new ne5(this, (byte) 4));
    }
}
