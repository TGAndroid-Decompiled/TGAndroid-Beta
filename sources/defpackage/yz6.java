package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class yz6 implements Animation.AnimationListener {
    public final byte a;
    public final i07 b;

    public yz6(i07 i07Var, byte b) {
        this.a = b;
        this.b = i07Var;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        switch (this.a) {
            case 0:
                this.b.j(true);
                return;
            default:
                return;
        }
    }

    @Override
    public final void onAnimationRepeat(Animation animation) {
        byte b = this.a;
    }

    @Override
    public final void onAnimationStart(Animation animation) {
        switch (this.a) {
            case 0:
                return;
            default:
                i07 i07Var = this.b;
                OverlayListView overlayListView = i07Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    t18 t18Var = (t18) obj;
                    if (!t18Var.j) {
                        t18Var.i = overlayListView.getDrawingTime();
                        t18Var.j = true;
                    }
                }
                i07Var.V.postDelayed(i07Var.F0, i07Var.y0);
                return;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
