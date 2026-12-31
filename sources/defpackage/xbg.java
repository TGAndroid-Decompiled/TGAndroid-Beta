package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class xbg implements Runnable {
    public final byte a;
    public final ybg b;

    public xbg(ybg ybgVar, byte b) {
        this.a = b;
        this.b = ybgVar;
    }

    @Override
    public final void run() {
        qbg a;
        byte b = this.a;
        ybg ybgVar = this.b;
        switch (b) {
            case 0:
                if (ybgVar.w != 0) {
                    ybgVar.i(false);
                    return;
                }
                return;
            default:
                int i = ybgVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    ybgVar.K = i2;
                    if (i2 == 0) {
                        if (ybgVar.L) {
                            a = ybgVar.r;
                        } else {
                            View view = ybgVar.I;
                            RectF rectF = oag.e;
                            WeakHashMap weakHashMap = fqf.a;
                            a = oag.a(ypf.a(view), view, view.getRootView());
                        }
                        ybgVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
