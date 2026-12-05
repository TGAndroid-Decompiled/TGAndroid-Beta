package defpackage;

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
public final class zy6 implements Animation.AnimationListener {
    public final byte a;
    public final jz6 b;

    public zy6(jz6 jz6Var, byte b) {
        this.a = b;
        this.b = jz6Var;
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
                jz6 jz6Var = this.b;
                OverlayListView overlayListView = jz6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    s08 s08Var = (s08) obj;
                    if (!s08Var.j) {
                        s08Var.i = overlayListView.getDrawingTime();
                        s08Var.j = true;
                    }
                }
                jz6Var.V.postDelayed(jz6Var.F0, jz6Var.y0);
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
