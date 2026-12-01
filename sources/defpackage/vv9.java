package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class vv9 implements Runnable {
    public final byte a;
    public final wv9 b;

    public vv9(wv9 wv9Var, byte b) {
        this.a = b;
        this.b = wv9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        wv9 wv9Var = this.b;
        switch (b) {
            case 0:
                wv9Var.requestLayout();
                return;
            default:
                xv9 xv9Var = wv9Var.P;
                OverScroller overScroller = wv9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -wv9Var.f();
                    float f4 = currY;
                    wv9Var.k(f4);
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
                        wv9Var.l(f2, f, 380.0f);
                        return;
                    }
                    wv9Var.postOnAnimation(wv9Var.s);
                    return;
                }
                if (xv9Var.e0 + xv9Var.i0 < a.getCurrentActionBarHeight() + xv9Var.R.b && xv9Var.i0 > (-wv9Var.f())) {
                    wv9Var.l(-wv9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
