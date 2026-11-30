package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class xw5 extends FrameLayout {
    public final cx5 a;

    public xw5(cx5 cx5Var, Context context) {
        super(context);
        this.a = cx5Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        cx5 cx5Var = this.a;
        Drawable drawable = cx5Var.l1;
        drawable.setBounds(0, cx5Var.u1 - cx5Var.t0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            cx5 cx5Var = this.a;
            if (cx5Var.u1 != 0 && motionEvent.getY() < cx5Var.u1) {
                cx5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.I0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2) - gl.m;
        cx5 cx5Var = this.a;
        TextView textView = cx5Var.r1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        yw5 yw5Var = cx5Var.p1;
        ((FrameLayout.LayoutParams) yw5Var.getLayoutParams()).topMargin = gl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = ck9.w(55.0f, ck9.y(58.0f, cx5Var.s1.size(), gl.M(80.0f)) + cx5Var.t0, measuredHeight);
        int i4 = size / 5;
        if (w < i4 * 3) {
            i3 = size - w;
        } else {
            i3 = i4 << 1;
        }
        if (yw5Var.getPaddingTop() != i3) {
            cx5Var.t1 = true;
            yw5Var.setPadding(0, i3, 0, 0);
            cx5Var.t1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a.t1) {
            return;
        }
        super.requestLayout();
    }
}
