package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class y01 extends fz7 {
    public final boolean g0;
    public final e11 h0;

    public y01(e11 e11Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = e11Var;
        this.g0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        e11 e11Var = this.h0;
        e11Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        e11Var.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            e11 e11Var = this.h0;
            if (y < e11Var.t0.getBounds().top) {
                e11Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        e11 e11Var = this.h0;
        e11Var.p1 = size;
        e11Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(e11Var.p1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
