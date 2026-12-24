package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class yd8 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final ae8 d;

    public yd8(ae8 ae8Var) {
        this.d = ae8Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        ae8 ae8Var = this.d;
        boolean contains = ae8Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (ae8Var.f != contains) {
            ae8Var.f = contains;
            ae8Var.invalidate();
            if (contains) {
                zd8 zd8Var = ae8Var.O;
                if (zd8Var != null) {
                    f = zd8Var.get();
                } else {
                    f = ae8Var.L.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return ae8Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ae8 ae8Var = this.d;
        if (ae8Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / ae8Var.e.height();
            float f4 = ae8Var.K;
            float f5 = ae8Var.J;
            float a = qhf.a(rl4.z(f4, f5, y, f3), f5, f4);
            zd8 zd8Var = ae8Var.O;
            if (zd8Var != null) {
                zd8Var.K1(a);
            } else {
                ae8Var.L.c = a;
            }
            ae8Var.x.f(true, a);
            Runnable runnable = ae8Var.M;
            if (runnable != null) {
                runnable.run();
            }
            ae8Var.invalidate();
        }
        return ae8Var.f;
    }
}
