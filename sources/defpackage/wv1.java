package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class wv1 extends ViewOutlineProvider {
    public final float a;
    public final float b;
    public final float c;

    public wv1(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        outline.setOval((int) (f - f2), (int) (f3 - f2), (int) (f + f2), (int) (f3 + f2));
        outline.setAlpha(0.28f);
    }
}
