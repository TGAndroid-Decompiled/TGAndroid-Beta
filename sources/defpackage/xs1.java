package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
public final class xs1 extends ote {
    public final wu1 O;

    public xs1(wu1 wu1Var, wue wueVar, Activity activity) {
        super(activity, wueVar);
        this.O = wu1Var;
    }

    public final void d() {
        int i = -(pm.M(16.0f) + getMeasuredHeight());
        wu1 wu1Var = this.O;
        int top = wu1Var.e0.getTop() - wu1Var.q1.getMeasuredHeight();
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
