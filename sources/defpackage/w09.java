package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Field;
public final class w09 extends y3d {
    public long A0;
    public boolean B0;
    public final v09 C0;
    public final a19 D0;

    public w09(a19 a19Var, Context context) {
        super(context);
        this.D0 = a19Var;
        try {
            Field declaredField = y3d.class.getDeclaredField("r");
            declaredField.setAccessible(true);
            v09 v09Var = new v09(this, getContext());
            this.C0 = v09Var;
            declaredField.set(this, v09Var);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final boolean A(MotionEvent motionEvent) {
        v09 v09Var;
        if (motionEvent.getAction() == 0) {
            this.A0 = System.currentTimeMillis();
            return true;
        }
        if (motionEvent.getAction() == 1) {
            if (System.currentTimeMillis() - this.A0 <= ViewConfiguration.getTapTimeout() && (v09Var = this.C0) != null && v09Var.isFinished()) {
                this.B0 = true;
                int i = (motionEvent.getX() > (getWidth() * 0.45f) ? 1 : (motionEvent.getX() == (getWidth() * 0.45f) ? 0 : -1));
                a19 a19Var = this.D0;
                int i2 = a19Var.z1;
                if (i > 0) {
                    if (i2 + 1 < a19Var.m1.size()) {
                        x(a19Var.z1 + 1, true);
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
        int M = cn.M(100.0f);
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
