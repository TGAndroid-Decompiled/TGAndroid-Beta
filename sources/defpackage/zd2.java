package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class zd2 implements gl8 {
    public final byte a;
    public final ViewGroup b;

    public zd2(ViewGroup viewGroup, byte b) {
        this.a = b;
        this.b = viewGroup;
    }

    @Override
    public final void a(float f, float f2) {
        byte b = this.a;
        ViewGroup viewGroup = this.b;
        switch (b) {
            case 0:
                ae2 ae2Var = (ae2) viewGroup;
                FrameLayout frameLayout = ae2Var.c;
                if (frameLayout != null) {
                    frameLayout.setAlpha(1.0f - f2);
                }
                ae2Var.f = f2;
                ae2Var.b();
                return;
            default:
                ((foa) viewGroup).invalidate();
                return;
        }
    }
}
