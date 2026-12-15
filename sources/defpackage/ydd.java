package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;
public final class ydd implements Runnable {
    public final byte a;
    public final zdd b;

    public ydd(zdd zddVar, byte b) {
        this.a = b;
        this.b = zddVar;
    }

    @Override
    public final void run() {
        rdd a;
        byte b = this.a;
        zdd zddVar = this.b;
        switch (b) {
            case 0:
                if (zddVar.w != 0) {
                    zddVar.i(false);
                    return;
                }
                return;
            default:
                int i = zddVar.H;
                if (i != 0) {
                    int i2 = i - 1;
                    zddVar.H = i2;
                    if (i2 == 0) {
                        if (zddVar.I) {
                            a = zddVar.r;
                        } else {
                            View view = zddVar.F;
                            RectF rectF = pcd.e;
                            WeakHashMap weakHashMap = vrc.a;
                            a = pcd.a(orc.a(view), view, view.getRootView());
                        }
                        zddVar.k(a, false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
