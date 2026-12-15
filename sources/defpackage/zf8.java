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
public final class zf8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final hg8 d;

    public zf8(hg8 hg8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = hg8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        hg8 hg8Var = this.d;
        Paint paint = hg8Var.q1;
        int i = hg8Var.r1 - hg8Var.r0;
        int M = bm.M(30.0f) + getMeasuredHeight() + hg8Var.r0;
        float M2 = bm.M(12.0f);
        int i2 = hg8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = bm.m;
        int i4 = i + i3;
        hg8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        hg8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(cyb.u0(cyb.b5, hg8Var.H0));
            int i5 = hg8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(hg8Var.s0, hg8Var.r0 + i4, getMeasuredWidth() - hg8Var.s0, bm.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int u0 = cyb.u0(cyb.b5, hg8Var.H0);
        paint.setColor(Color.argb((int) (hg8Var.k1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(hg8Var.s0, 0.0f, getMeasuredWidth() - hg8Var.s0, bm.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            hg8 hg8Var = this.d;
            if (hg8Var.r1 != 0 && motionEvent.getY() < hg8Var.r1 && hg8Var.k1.getAlpha() == 0.0f) {
                hg8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hg8 hg8Var = this.d;
        hg8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        hg8Var.p1 = false;
        hg8Var.z0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        hg8 hg8Var = this.d;
        ag8 ag8Var = hg8Var.i1;
        int i4 = hg8Var.s0;
        setPadding(i4, bm.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) hg8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = bm.M(80.0f);
        v64 v64Var = hg8Var.h1;
        int i5 = ((hg8) v64Var.a).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup l0 = v64Var.l0(this.c, i6);
            l0.measure(i, 0);
            M += l0.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (ag8Var.getPaddingTop() != i3) {
            ag8Var.getPaddingTop();
            ag8Var.setPadding(0, i3, 0, 0);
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
