package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xj3 implements Runnable {
    public final byte a;
    public final wl3 b;

    public xj3(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                wl3Var.d.f();
                return;
            case 1:
                xl3 xl3Var = wl3Var.L;
                tl3 tl3Var = wl3Var.a;
                if (tl3Var != null && tl3Var.getScrollState() == 0 && wl3Var.a.getChildCount() > 0 && wl3Var.a.getLayoutManager() != null) {
                    if (wl3Var.s == 0 && xl3Var.x3() && wl3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = xl3Var.O;
                    l96 l96Var = (l96) wl3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < wl3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(wl3Var.a.getChildAt(i4));
                        View childAt = wl3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - wl3Var.a.getPaddingTop();
                        if (xl3Var.L) {
                            f = 0.0f;
                        }
                        if (wl3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((wl3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            l96Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                wl3Var.d.S(wl3Var.J);
                wl3Var.L.R = true;
                tl3 tl3Var2 = wl3Var.a;
                tl3Var2.l3 = true;
                wl3Var.I = false;
                tl3Var2.invalidate();
                return;
        }
    }
}
