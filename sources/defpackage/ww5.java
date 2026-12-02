package defpackage;

import android.content.Context;
public final class ww5 extends grb {
    public final xw5 E;
    public final fw3 x;
    public boolean y;

    public ww5(xw5 xw5Var, Context context) {
        super(context);
        this.E = xw5Var;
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
