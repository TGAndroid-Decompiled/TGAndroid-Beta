package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class wv9 implements Runnable {
    public final byte a;
    public final xv9 b;

    public wv9(xv9 xv9Var, byte b) {
        this.a = b;
        this.b = xv9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        xv9 xv9Var = this.b;
        switch (b) {
            case 0:
                xv9Var.requestLayout();
                return;
            default:
                yv9 yv9Var = xv9Var.P;
                OverScroller overScroller = xv9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -xv9Var.f();
                    float f4 = currY;
                    xv9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), gl.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), gl.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        xv9Var.l(f2, f, 380.0f);
                        return;
                    }
                    xv9Var.postOnAnimation(xv9Var.s);
                    return;
                }
                if (yv9Var.e0 + yv9Var.i0 < a.getCurrentActionBarHeight() + yv9Var.R.b && yv9Var.i0 > (-xv9Var.f())) {
                    xv9Var.l(-xv9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
