package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class vx6 implements Animation.AnimationListener {
    public final byte a;
    public final fy6 b;

    public vx6(fy6 fy6Var, byte b) {
        this.a = b;
        this.b = fy6Var;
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
                fy6 fy6Var = this.b;
                OverlayListView overlayListView = fy6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ty7 ty7Var = (ty7) obj;
                    if (!ty7Var.j) {
                        ty7Var.i = overlayListView.getDrawingTime();
                        ty7Var.j = true;
                    }
                }
                fy6Var.V.postDelayed(fy6Var.F0, fy6Var.y0);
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
