package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class wyc extends FrameLayout {
    public View a;
    public float b;
    public int c;
    public final md d;
    public final hzc e;

    public wyc(hzc hzcVar, Context context) {
        super(context);
        this.e = hzcVar;
        this.d = new md(this, (byte) 11);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.d);
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnPreDrawListener(this.d);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.c1();
    }
}
