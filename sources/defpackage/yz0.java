package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
public final class yz0 extends et7 {
    public final boolean g0;
    public final d01 h0;

    public yz0(d01 d01Var, Context context, boolean z, boolean z2) {
        super(context);
        this.h0 = d01Var;
        this.g0 = z;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        d01 d01Var = this.h0;
        d01Var.N0(canvas, this);
        super.dispatchDraw(canvas);
        d01Var.M0(canvas, this);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            d01 d01Var = this.h0;
            if (y < d01Var.t0.getBounds().top) {
                d01Var.dismiss();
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
        d01 d01Var = this.h0;
        d01Var.p1 = size;
        d01Var.J0(i, i2);
        if (this.g0) {
            i2 = View.MeasureSpec.makeMeasureSpec(d01Var.p1, 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
