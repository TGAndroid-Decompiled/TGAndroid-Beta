package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class wdd implements Runnable {
    public final byte a;
    public final xdd b;

    public wdd(xdd xddVar, byte b) {
        this.a = b;
        this.b = xddVar;
    }

    @Override
    public final void run() {
        pdd a;
        byte b = this.a;
        xdd xddVar = this.b;
        switch (b) {
            case 0:
                if (xddVar.w != 0) {
                    xddVar.i(false);
                    return;
                }
                return;
            default:
                int i = xddVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    xddVar.H = i2;
                    if (i2 == 0) {
                        if (xddVar.I) {
                            a = xddVar.r;
                        } else {
                            View view = xddVar.F;
                            RectF rectF = ncd.e;
                            WeakHashMap weakHashMap = trc.a;
                            a = ncd.a(mrc.a(view), view, view.getRootView());
                        }
                        xddVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
