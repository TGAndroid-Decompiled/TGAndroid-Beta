package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class z3c extends zz3 {
    public final b4c l2;

    public z3c(b4c b4cVar, Context context) {
        super(context);
        this.l2 = b4cVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ba4 ba4Var = this.l2.M;
        if (ba4Var != null && ba4Var.getVisibility() == 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.l2.m();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l2.m();
    }
}
