package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class z8b extends tff {
    public boolean c0;
    public final z9b d0;

    public z8b(z9b z9bVar, Activity activity) {
        super(activity, null);
        this.d0 = z9bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z9b z9bVar = this.d0;
            if (z9bVar.n0 != null) {
                View currentView = getCurrentView();
                yk1 yk1Var = z9bVar.n0;
                if (currentView == yk1Var) {
                    boolean H = yk1Var.H(motionEvent.getX() - z9bVar.n0.getX(), motionEvent.getY() - z9bVar.n0.getY());
                    yk1Var.T0 = H;
                    if (H && yk1Var.d1.b.canScrollHorizontally(-1)) {
                        z = true;
                        this.c0 = z;
                    }
                }
            }
            z = false;
            this.c0 = z;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.c0 = false;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.c0 = false;
            }
            throw th;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.c0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.c0 && B(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void u() {
        z9b z9bVar = this.d0;
        z9bVar.x0(z9bVar.l0.getCurrentPosition(), true);
        z9bVar.y0(false, 0.0f);
    }

    @Override
    public final void w(boolean z) {
        z9b z9bVar = this.d0;
        float positionAnimated = z9bVar.l0.getPositionAnimated();
        z9bVar.y0(!z, positionAnimated);
        if (!z) {
            z9bVar.x0(Math.round(positionAnimated), true);
        }
    }
}
