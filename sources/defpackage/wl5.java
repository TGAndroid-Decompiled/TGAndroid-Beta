package defpackage;

import android.content.Context;
public final class wl5 extends j3b {
    public final yl5 r;

    public wl5(yl5 yl5Var, Context context) {
        super(context);
        this.r = yl5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.b.setPaused(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.b.setPaused(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.a.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight() - nm.M(52.0f));
    }
}
