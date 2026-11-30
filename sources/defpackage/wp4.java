package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class wp4 implements Runnable {
    public final byte a;
    public final xp4 b;

    public wp4(xp4 xp4Var, byte b) {
        this.a = b;
        this.b = xp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xp4 xp4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = xp4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                xp4Var.a();
                View view = xp4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && xp4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    xp4Var.h = true;
                    return;
                }
                return;
        }
    }
}
