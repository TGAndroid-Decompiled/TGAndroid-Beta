package defpackage;

import android.widget.OverScroller;
import org.telegram.ui.ActionBar.a;
public final class w8a implements Runnable {
    public final byte a;
    public final x8a b;

    public w8a(x8a x8aVar, byte b) {
        this.a = b;
        this.b = x8aVar;
    }

    @Override
    public final void run() {
        float f;
        byte b = this.a;
        x8a x8aVar = this.b;
        switch (b) {
            case 0:
                x8aVar.requestLayout();
                return;
            default:
                y8a y8aVar = x8aVar.S;
                OverScroller overScroller = x8aVar.r;
                float f2 = 0.0f;
                if (overScroller.computeScrollOffset()) {
                    int currY = overScroller.getCurrY();
                    float f3 = -x8aVar.f();
                    float f4 = currY;
                    x8aVar.k(f4);
                    if ((f4 <= f3 || currY >= 0) && !overScroller.isFinished()) {
                        if (currY >= 0) {
                            f = Math.min(overScroller.getCurrVelocity(), an.M(1200.0f));
                        } else {
                            f = -Math.min(overScroller.getCurrVelocity(), an.M(2400.0f));
                        }
                        overScroller.abortAnimation();
                        if (currY < 0) {
                            f2 = f3;
                        }
                        x8aVar.l(f2, f, 380.0f);
                        return;
                    }
                    x8aVar.postOnAnimation(x8aVar.s);
                    return;
                }
                if (y8aVar.h0 + y8aVar.l0 < a.getCurrentActionBarHeight() + y8aVar.U.b && y8aVar.l0 > (-x8aVar.f())) {
                    x8aVar.l(-x8aVar.f(), 0.0f, 180.0f);
                    return;
                }
                return;
        }
    }
}
