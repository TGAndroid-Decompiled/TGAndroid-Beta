package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class yc8 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final ad8 d;

    public yc8(ad8 ad8Var) {
        this.d = ad8Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        ad8 ad8Var = this.d;
        boolean contains = ad8Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (ad8Var.f != contains) {
            ad8Var.f = contains;
            ad8Var.invalidate();
            if (contains) {
                zc8 zc8Var = ad8Var.O;
                if (zc8Var != null) {
                    f = zc8Var.get();
                } else {
                    f = ad8Var.L.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return ad8Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ad8 ad8Var = this.d;
        if (ad8Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / ad8Var.e.height();
            float f4 = ad8Var.K;
            float f5 = ad8Var.J;
            float a = igf.a(pl4.z(f4, f5, y, f3), f5, f4);
            zc8 zc8Var = ad8Var.O;
            if (zc8Var != null) {
                zc8Var.J1(a);
            } else {
                ad8Var.L.c = a;
            }
            ad8Var.x.f(true, a);
            Runnable runnable = ad8Var.M;
            if (runnable != null) {
                runnable.run();
            }
            ad8Var.invalidate();
        }
        return ad8Var.f;
    }
}
