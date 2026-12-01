package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class yy5 extends FrameLayout {
    public final dz5 a;

    public yy5(dz5 dz5Var, Context context) {
        super(context);
        this.a = dz5Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        dz5 dz5Var = this.a;
        Drawable drawable = dz5Var.h1;
        drawable.setBounds(0, dz5Var.q1 - dz5Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            dz5 dz5Var = this.a;
            if (dz5Var.q1 != 0 && motionEvent.getY() < dz5Var.q1) {
                dz5Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.C0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2) - gl.m;
        dz5 dz5Var = this.a;
        TextView textView = dz5Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        zy5 zy5Var = dz5Var.l1;
        ((FrameLayout.LayoutParams) zy5Var.getLayoutParams()).topMargin = gl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = jm9.v(55.0f, jm9.y(58.0f, dz5Var.o1.size(), gl.M(80.0f)) + dz5Var.r0, measuredHeight);
        int i4 = size / 5;
        if (v < i4 * 3) {
            i3 = size - v;
        } else {
            i3 = i4 << 1;
        }
        if (zy5Var.getPaddingTop() != i3) {
            dz5Var.p1 = true;
            zy5Var.setPadding(0, i3, 0, 0);
            dz5Var.p1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a.p1) {
            return;
        }
        super.requestLayout();
    }
}
