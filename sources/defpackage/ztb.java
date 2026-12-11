package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class ztb extends ww3 {
    public final bub i2;

    public ztb(bub bubVar, Context context) {
        super(context);
        this.i2 = bubVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        o64 o64Var = this.i2.J;
        if (o64Var != null && o64Var.getVisibility() == 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i2.m();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i2.m();
    }
}
