package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
public final class xj2 extends NestedScrollView {
    public boolean W;
    public final bk2 a0;

    public xj2(bk2 bk2Var, Activity activity) {
        super(activity);
        this.a0 = bk2Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        bk2 bk2Var = this.a0;
        int scrollY = (int) ((getScrollY() + (bk2Var.m1 - bk2Var.r0)) - getTranslationY());
        Drawable drawable = bk2Var.h1;
        drawable.setBounds(0, scrollY, getMeasuredWidth(), gl.M(19.0f) + bk2Var.j1.getMeasuredHeight() + scrollY + bk2Var.r0);
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            bk2 bk2Var = this.a0;
            if (bk2Var.m1 != 0 && motionEvent.getY() < bk2Var.m1) {
                bk2Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a0.y0();
    }

    @Override
    public final void onMeasure(int r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj2.onMeasure(int, int):void");
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        this.a0.y0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.W) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.a0.y0();
    }
}
