package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class xe2 implements ql8 {
    public final byte a;
    public final ViewGroup b;

    public xe2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ye2 ye2Var = (ye2) viewGroup;
                FrameLayout frameLayout = ye2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                ye2Var.f = f2;
                ye2Var.b();
                return;
            default:
                ((ooa) viewGroup).invalidate();
                return;
        }
    }
}
