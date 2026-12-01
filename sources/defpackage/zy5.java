package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class zy5 extends FrameLayout {
    public final ez5 a;

    public zy5(ez5 ez5Var, Context context) {
        super(context);
        this.a = ez5Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ez5 ez5Var = this.a;
        Drawable drawable = ez5Var.h1;
        drawable.setBounds(0, ez5Var.q1 - ez5Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ez5 ez5Var = this.a;
            if (ez5Var.q1 != 0 && motionEvent.getY() < ez5Var.q1) {
                ez5Var.dismiss();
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
        ez5 ez5Var = this.a;
        TextView textView = ez5Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        az5 az5Var = ez5Var.l1;
        ((FrameLayout.LayoutParams) az5Var.getLayoutParams()).topMargin = gl.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int v = mm9.v(55.0f, mm9.y(58.0f, ez5Var.o1.size(), gl.M(80.0f)) + ez5Var.r0, measuredHeight);
        int i4 = size / 5;
        if (v < i4 * 3) {
            i3 = size - v;
        } else {
            i3 = i4 << 1;
        }
        if (az5Var.getPaddingTop() != i3) {
            ez5Var.p1 = true;
            az5Var.setPadding(0, i3, 0, 0);
            ez5Var.p1 = false;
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
