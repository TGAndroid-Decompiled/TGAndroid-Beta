package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class x07 implements Animation.AnimationListener {
    public final byte a;
    public final g17 b;

    public x07(g17 g17Var, byte b) {
        this.a = b;
        this.b = g17Var;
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
                g17 g17Var = this.b;
                OverlayListView overlayListView = g17Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    h38 h38Var = (h38) obj;
                    if (!h38Var.j) {
                        h38Var.i = overlayListView.getDrawingTime();
                        h38Var.j = true;
                    }
                }
                g17Var.Y.postDelayed(g17Var.I0, g17Var.B0);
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
