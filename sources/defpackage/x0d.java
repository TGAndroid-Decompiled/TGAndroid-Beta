package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class x0d extends FrameLayout {
    public View a;
    public float b;
    public int c;
    public final nd d;
    public final i1d e;

    public x0d(i1d i1dVar, Context context) {
        super(context);
        this.e = i1dVar;
        this.d = new nd(this, (byte) 11);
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
