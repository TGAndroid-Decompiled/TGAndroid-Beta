package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class yf2 implements cs8 {
    public final byte a;
    public final ViewGroup b;

    public yf2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                zf2 zf2Var = (zf2) viewGroup;
                FrameLayout frameLayout = zf2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                zf2Var.f = f2;
                zf2Var.b();
                return;
            default:
                ((nva) viewGroup).invalidate();
                return;
        }
    }
}
