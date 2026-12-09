package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
public final class z48 extends GestureDetector.SimpleOnGestureListener {
    public float a;
    public boolean b;
    public float c;
    public final b58 d;

    public z48(b58 b58Var) {
        this.d = b58Var;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        float f;
        b58 b58Var = this.d;
        boolean contains = b58Var.e.contains(motionEvent.getX(), motionEvent.getY());
        if (b58Var.f != contains) {
            b58Var.f = contains;
            b58Var.invalidate();
            if (contains) {
                a58 a58Var = b58Var.L;
                if (a58Var != null) {
                    f = a58Var.get();
                } else {
                    f = b58Var.I.c;
                }
                this.a = f;
                this.b = false;
            }
        }
        return b58Var.f;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        b58 b58Var = this.d;
        if (b58Var.f) {
            if (!this.b) {
                this.c = motionEvent.getY() - motionEvent2.getY();
                this.b = true;
            }
            float f3 = this.a;
            float y = ((motionEvent.getY() - motionEvent2.getY()) - this.c) / b58Var.e.height();
            float f4 = b58Var.H;
            float f5 = b58Var.G;
            float a = r2f.a(bh4.A(f4, f5, y, f3), f5, f4);
            a58 a58Var = b58Var.L;
            if (a58Var != null) {
                a58Var.Q(a);
            } else {
                b58Var.I.c = a;
            }
            b58Var.x.e(true, a);
            Runnable runnable = b58Var.J;
            if (runnable != null) {
                runnable.run();
            }
            b58Var.invalidate();
        }
        return b58Var.f;
    }
}
