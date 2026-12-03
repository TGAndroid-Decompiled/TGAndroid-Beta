package defpackage;

import android.content.Context;
public final class vw5 extends frb {
    public final ww5 E;
    public final fw3 x;
    public boolean y;

    public vw5(ww5 ww5Var, Context context) {
        super(context);
        this.E = ww5Var;
        this.x = new fw3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fw3 fw3Var = this.x;
        ol.r(fw3Var);
        if (this.y) {
            ol.e3(fw3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ol.r(this.x);
    }
}
