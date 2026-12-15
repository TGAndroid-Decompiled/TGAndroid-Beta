package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class y07 implements Animation.AnimationListener {
    public final byte a;
    public final i17 b;

    public y07(i17 i17Var, byte b) {
        this.a = b;
        this.b = i17Var;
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
                i17 i17Var = this.b;
                OverlayListView overlayListView = i17Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    d38 d38Var = (d38) obj;
                    if (!d38Var.j) {
                        d38Var.i = overlayListView.getDrawingTime();
                        d38Var.j = true;
                    }
                }
                i17Var.V.postDelayed(i17Var.F0, i17Var.y0);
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
