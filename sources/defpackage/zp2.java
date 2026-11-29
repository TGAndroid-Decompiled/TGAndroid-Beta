package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class zp2 extends FrameLayout {
    public final mn a;
    public float b;
    private final Path c;
    public final dq2 d;

    public zp2(dq2 dq2Var, Context context) {
        super(context);
        this.d = dq2Var;
        this.a = new mn(250L, this, r53.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        dq2 dq2Var = this.d;
        View[] viewPages = dq2Var.n1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                bq2 bq2Var = (bq2) view;
                this.b = (bq2Var.b() * Utilities.i(1.0f - Math.abs(bq2Var.getTranslationX() / bq2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (bq2Var.getVisibility() == 0) {
                    bq2Var.c();
                }
            }
        }
        if (this.b <= hm.m) {
            f = 1.0f;
        }
        float e = this.a.e(false, f);
        float max = (Math.max(hm.m, this.b) - (hm.m * e)) - (hm.L(10.0f) * Math.max(dq2Var.l1.e, dq2Var.m1.e));
        this.b = max;
        RectF rectF = hm.P;
        rectF.set(dq2Var.u0, max, getWidth() - dq2Var.u0, hm.L(8.0f) + getHeight());
        float U1 = hm.U1(e, hm.L(14.0f), 0);
        canvas.drawRoundRect(rectF, U1, U1, dq2Var.J1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, U1, U1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.b) {
            this.d.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
