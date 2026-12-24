package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class w1a implements Runnable {
    public final byte a;
    public final x1a b;

    public w1a(x1a x1aVar, byte b) {
        this.a = b;
        this.b = x1aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        x1a x1aVar = this.b;
        switch (b) {
            case 0:
                x1aVar.requestLayout();
                return;
            default:
                y1a y1aVar = x1aVar.P;
                OverScroller overScroller = x1aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -x1aVar.f();
                    float f4 = currY;
                    x1aVar.k(f4);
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
                        x1aVar.l(f2, f, 380.0f);
                        return;
                    }
                    x1aVar.postOnAnimation(x1aVar.s);
                    return;
                }
                if (y1aVar.e0 + y1aVar.i0 < a.getCurrentActionBarHeight() + y1aVar.R.b && y1aVar.i0 > (-x1aVar.f())) {
                    x1aVar.l(-x1aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
