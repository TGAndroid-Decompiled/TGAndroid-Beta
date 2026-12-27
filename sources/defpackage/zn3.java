package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class zn3 implements Runnable {
    public final byte a;
    public final yp3 b;

    public zn3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                yp3Var.d.f();
                return;
            case 1:
                zp3 zp3Var = yp3Var.O;
                vp3 vp3Var = yp3Var.a;
                if (vp3Var != null && vp3Var.getScrollState() == 0 && yp3Var.a.getChildCount() > 0 && yp3Var.a.getLayoutManager() != null) {
                    if (yp3Var.s == 0 && zp3Var.F3() && yp3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = zp3Var.R;
                    xh6 xh6Var = (xh6) yp3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < yp3Var.a.getChildCount(); i4++) {
                        int U = RecyclerView.U(yp3Var.a.getChildAt(i4));
                        View childAt = yp3Var.a.getChildAt(i4);
                        if (U != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = U;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - yp3Var.a.getPaddingTop();
                        if (zp3Var.O) {
                            f = 0.0f;
                        }
                        if (yp3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((yp3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            xh6Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                yp3Var.d.S(yp3Var.M);
                yp3Var.O.U = true;
                vp3 vp3Var2 = yp3Var.a;
                vp3Var2.n3 = true;
                yp3Var.L = false;
                vp3Var2.invalidate();
                return;
        }
    }
}
