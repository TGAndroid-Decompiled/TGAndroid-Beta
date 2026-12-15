package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class xz9 implements Runnable {
    public final byte a;
    public final yz9 b;

    public xz9(yz9 yz9Var, byte b) {
        this.a = b;
        this.b = yz9Var;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        yz9 yz9Var = this.b;
        switch (b) {
            case 0:
                yz9Var.requestLayout();
                return;
            default:
                zz9 zz9Var = yz9Var.P;
                OverScroller overScroller = yz9Var.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -yz9Var.f();
                    float f4 = currY;
                    yz9Var.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), bm.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), bm.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        yz9Var.l(f2, f, 380.0f);
                        return;
                    }
                    yz9Var.postOnAnimation(yz9Var.s);
                    return;
                }
                if (zz9Var.e0 + zz9Var.i0 < a.getCurrentActionBarHeight() + zz9Var.R.b && zz9Var.i0 > (-yz9Var.f())) {
                    yz9Var.l(-yz9Var.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
