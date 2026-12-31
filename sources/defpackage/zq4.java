package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
public final class zq4 implements Runnable {
    public final byte a;
    public final ar4 b;

    public zq4(ar4 ar4Var, byte b) {
        this.a = b;
        this.b = ar4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ar4 ar4Var = this.b;
        switch (b) {
            case 0:
                ViewParent parent = ar4Var.d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                ar4Var.a();
                View view = ar4Var.d;
                if (view.isEnabled() && !view.isLongClickable() && ar4Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    ar4Var.h = true;
                    return;
                }
                return;
        }
    }
}
