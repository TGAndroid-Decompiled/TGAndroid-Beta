package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class y86 extends FrameLayout {
    public final d96 a;

    public y86(d96 d96Var, Context context) {
        super(context);
        this.a = d96Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d96 d96Var = this.a;
        Drawable drawable = d96Var.k1;
        drawable.setBounds(0, d96Var.t1 - d96Var.u0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            d96 d96Var = this.a;
            if (d96Var.t1 != 0 && motionEvent.getY() < d96Var.t1) {
                d96Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.D0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2) - cn.m;
        d96 d96Var = this.a;
        TextView textView = d96Var.q1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        z86 z86Var = d96Var.o1;
        ((FrameLayout.LayoutParams) z86Var.getLayoutParams()).topMargin = cn.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = dg9.w(55.0f, dg9.y(58.0f, d96Var.r1.size(), cn.M(80.0f)) + d96Var.u0, measuredHeight);
        int i4 = size / 5;
        if (w < i4 * 3) {
            i3 = size - w;
        } else {
            i3 = i4 << 1;
        }
        if (z86Var.getPaddingTop() != i3) {
            d96Var.s1 = true;
            z86Var.setPadding(0, i3, 0, 0);
            d96Var.s1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a.s1) {
            return;
        }
        super.requestLayout();
    }
}
