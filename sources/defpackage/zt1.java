package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class zt1 extends mwb {
    public final gw1 L;

    public zt1(gw1 gw1Var, rxb rxbVar, Activity activity) {
        super(activity, rxbVar);
        this.L = gw1Var;
    }

    public final void d() {
        int i = -(bm.M(16.0f) + getMeasuredHeight());
        gw1 gw1Var = this.L;
        int top = gw1Var.a0.getTop() - gw1Var.m1.getMeasuredHeight();
        setTranslationY(top - ((1.0f - getPrepareProgress()) * (top + i)));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        d();
    }
}
