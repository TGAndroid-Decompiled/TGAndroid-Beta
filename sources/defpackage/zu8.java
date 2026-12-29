package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
public final class zu8 extends ajf {
    public long A0;
    public boolean B0;
    public final yu8 C0;
    public final dv8 D0;

    public zu8(dv8 dv8Var, Context context) {
        super(context);
        this.D0 = dv8Var;
        try {
            Field declaredField = ajf.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            yu8 yu8Var = new yu8(this, getContext());
            this.C0 = yu8Var;
            declaredField.set(this, yu8Var);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        yu8 yu8Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (yu8Var = this.C0) != null && yu8Var.isFinished()) {
                this.B0 = true;
                int i = (motionEvent.getX() > (getWidth() * 0.45f) ? 1 : (motionEvent.getX() == (getWidth() * 0.45f) ? 0 : -1));
                dv8 dv8Var = this.D0;
                int i2 = dv8Var.z1;
                if (i > 0) {
                    if (i2 + 1 < dv8Var.m1.size()) {
                        x(dv8Var.z1 + 1, true);
                    }
                } else {
                    int i3 = i2 - 1;
                    if (i3 >= 0) {
                        x(i3, true);
                    }
                }
                this.B0 = false;
                return false;
            }
        } else if (motionEvent.getAction() == 3) {
            this.A0 = -1L;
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
        int M = nm.M(100.0f);
        if (getChildCount() > 0) {
            getChildAt(0).measure(i, 0);
            M = getChildAt(0).getMeasuredHeight();
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M + this.D0.E1, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.D0.u1) {
            boolean A = A(motionEvent);
            if (!super.onTouchEvent(motionEvent) && !A) {
                return false;
            }
            return true;
        }
        return false;
    }
}
