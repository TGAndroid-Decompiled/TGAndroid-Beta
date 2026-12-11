package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class zt1 extends zub {
    public final hw1 L;

    public zt1(hw1 hw1Var, ewb ewbVar, Activity activity) {
        super(activity, ewbVar);
        this.L = hw1Var;
    }

    public final void d() {
        int i = -(am.M(16.0f) + getMeasuredHeight());
        hw1 hw1Var = this.L;
        int top = hw1Var.a0.getTop() - hw1Var.m1.getMeasuredHeight();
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
