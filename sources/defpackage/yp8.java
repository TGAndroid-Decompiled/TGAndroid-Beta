package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
public final class yp8 extends foc {
    public final cq8 A0;
    public long x0;
    public boolean y0;
    public final xp8 z0;

    public yp8(cq8 cq8Var, Context context) {
        super(context);
        this.A0 = cq8Var;
        try {
            Field declaredField = foc.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            xp8 xp8Var = new xp8(this, getContext());
            this.z0 = xp8Var;
            declaredField.set(this, xp8Var);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        xp8 xp8Var;
        if (motionEvent.getAction() == 0) {
            this.x0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.x0 <= ViewConfiguration.getTapTimeout() && (xp8Var = this.z0) != null && xp8Var.isFinished()) {
                this.y0 = true;
                int i = (motionEvent.getX() > (getWidth() * 0.45f) ? 1 : (motionEvent.getX() == (getWidth() * 0.45f) ? 0 : -1));
                cq8 cq8Var = this.A0;
                int i2 = cq8Var.w1;
                if (i > 0) {
                    if (i2 + 1 < cq8Var.j1.size()) {
                        x(cq8Var.w1 + 1, true);
                    }
                } else {
                    int i3 = i2 - 1;
                    if (i3 >= 0) {
                        x(i3, true);
                    }
                }
                this.y0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.x0 = -1L;
        }
        return false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            A(motionEvent);
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M = ol.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.A0.B1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.A0.r1) {
            boolean A = A(motionEvent);
            if (!super.onTouchEvent(motionEvent) && !A) {
                return false;
            }
            return true;
        }
        return false;
    }
}
