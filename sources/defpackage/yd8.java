package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class yd8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final ge8 d;

    public yd8(ge8 ge8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = ge8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ge8 ge8Var = this.d;
        Paint paint = ge8Var.q1;
        int i = ge8Var.r1 - ge8Var.r0;
        int M = ul.M(30.0f) + getMeasuredHeight() + ge8Var.r0;
        float M2 = ul.M(12.0f);
        int i2 = ge8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = ul.m;
        int i4 = i + i3;
        ge8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        ge8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(svb.w0(svb.h5, ge8Var.H0));
            int i5 = ge8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(ge8Var.s0, ge8Var.r0 + i4, getMeasuredWidth() - ge8Var.s0, ul.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int w0 = svb.w0(svb.h5, ge8Var.H0);
        paint.setColor(Color.argb((int) (ge8Var.k1.getAlpha() * 255.0f), (int) (Color.red(w0) * 0.8f), (int) (Color.green(w0) * 0.8f), (int) (Color.blue(w0) * 0.8f)));
        canvas.drawRect(ge8Var.s0, 0.0f, getMeasuredWidth() - ge8Var.s0, ul.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ge8 ge8Var = this.d;
            if (ge8Var.r1 != 0 && motionEvent.getY() < ge8Var.r1 && ge8Var.k1.getAlpha() == 0.0f) {
                ge8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ge8 ge8Var = this.d;
        ge8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        ge8Var.p1 = false;
        ge8Var.z0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        ge8 ge8Var = this.d;
        zd8 zd8Var = ge8Var.i1;
        int i4 = ge8Var.s0;
        setPadding(i4, ul.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) ge8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = ul.M(80.0f);
        pm4 pm4Var = ge8Var.h1;
        int i5 = ((ge8) pm4Var.a).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup T = pm4Var.T(this.c, i6);
            T.measure(i, 0);
            M += T.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (zd8Var.getPaddingTop() != i3) {
            zd8Var.getPaddingTop();
            zd8Var.setPadding(0, i3, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
