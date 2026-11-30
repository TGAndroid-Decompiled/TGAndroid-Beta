package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class xw6 implements Animation.AnimationListener {
    public final byte a;
    public final hx6 b;

    public xw6(hx6 hx6Var, byte b) {
        this.a = b;
        this.b = hx6Var;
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
                hx6 hx6Var = this.b;
                OverlayListView overlayListView = hx6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    px7 px7Var = (px7) obj;
                    if (!px7Var.j) {
                        px7Var.i = overlayListView.getDrawingTime();
                        px7Var.j = true;
                    }
                }
                hx6Var.V.postDelayed(hx6Var.F0, hx6Var.y0);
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
