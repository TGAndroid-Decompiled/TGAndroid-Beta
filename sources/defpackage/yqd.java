package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class yqd implements Runnable {
    public final byte a;
    public final zqd b;

    public yqd(zqd zqdVar, byte b) {
        this.a = b;
        this.b = zqdVar;
    }

    @Override
    public final void run() {
        rqd a;
        byte b = this.a;
        zqd zqdVar = this.b;
        switch (b) {
            case 0:
                if (zqdVar.w != 0) {
                    zqdVar.i(false);
                    return;
                }
                return;
            default:
                int i = zqdVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    zqdVar.K = i2;
                    if (i2 == 0) {
                        if (zqdVar.L) {
                            a = zqdVar.r;
                        } else {
                            View view = zqdVar.I;
                            RectF rectF = ppd.e;
                            WeakHashMap weakHashMap = m4d.a;
                            a = ppd.a(f4d.a(view), view, view.getRootView());
                        }
                        zqdVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
