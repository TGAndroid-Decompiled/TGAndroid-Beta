package defpackage;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;
public final class w95 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final byte a;
    public final Object b;

    public w95(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qi4) obj).run();
                return;
            case 1:
                ((f36) obj).d();
                return;
            case 2:
                String str = LaunchActivity.D1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = gp9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = am.q;
                j10.q(point.y, m);
                int i = (measuredHeight - am.n) - am.m;
                if (i > am.M(100.0f) && i < point.y && am.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (o21.a) {
                        j10.q(point.y, new StringBuilder("fix display size y to "));
                        return;
                    }
                    return;
                }
                return;
            case 3:
                zyb zybVar = (zyb) obj;
                zybVar.R = SystemClock.elapsedRealtime() + 1500;
                zybVar.m0.invalidate();
                return;
            default:
                t3d t3dVar = (t3d) obj;
                PopupWindow popupWindow = t3dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    t3dVar.c();
                    return;
                }
                return;
        }
    }
}
