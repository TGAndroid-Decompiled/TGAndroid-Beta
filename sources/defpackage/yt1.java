package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class yt1 extends hub {
    public final gw1 L;

    public yt1(gw1 gw1Var, nvb nvbVar, Activity activity) {
        super(activity, nvbVar);
        this.L = gw1Var;
    }

    public final void d() {
        int i = -(ul.M(16.0f) + getMeasuredHeight());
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
