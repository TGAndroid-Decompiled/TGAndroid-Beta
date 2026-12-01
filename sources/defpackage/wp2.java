package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class wp2 extends FrameLayout {
    public final lm a;
    public float b;
    private final Path c;
    public final aq2 d;

    public wp2(aq2 aq2Var, Context context) {
        super(context);
        this.d = aq2Var;
        this.a = new lm(250L, this, q53.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        aq2 aq2Var = this.d;
        View[] viewPages = aq2Var.j1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                yp2 yp2Var = (yp2) view;
                this.b = (yp2Var.b() * Utilities.i(1.0f - Math.abs(yp2Var.getTranslationX() / yp2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (yp2Var.getVisibility() == 0) {
                    yp2Var.c();
                }
            }
        }
        if (this.b <= gl.m) {
            f = 1.0f;
        }
        float e = this.a.e(false, f);
        float max = (Math.max(gl.m, this.b) - (gl.m * e)) - (gl.M(10.0f) * Math.max(aq2Var.h1.e, aq2Var.i1.e));
        this.b = max;
        RectF rectF = gl.P;
        rectF.set(aq2Var.s0, max, getWidth() - aq2Var.s0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, aq2Var.F1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
