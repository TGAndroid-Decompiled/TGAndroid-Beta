package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class xr4 implements Runnable {
    public final byte a;
    public final yr4 b;

    public xr4(yr4 yr4Var, byte b) {
        this.a = b;
        this.b = yr4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yr4 yr4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = yr4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                yr4Var.a();
                View view = yr4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && yr4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    yr4Var.h = true;
                    return;
                }
                return;
        }
    }
}
