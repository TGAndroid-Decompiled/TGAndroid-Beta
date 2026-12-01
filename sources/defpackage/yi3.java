package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class yi3 implements Runnable {
    public final byte a;
    public final xk3 b;

    public yi3(xk3 xk3Var, byte b) {
        this.a = b;
        this.b = xk3Var;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        int i = 1;
        xk3 xk3Var = this.b;
        switch (b) {
            case 0:
                xk3Var.d.f();
                return;
            case 1:
                yk3 yk3Var = xk3Var.L;
                uk3 uk3Var = xk3Var.a;
                if (uk3Var != null && uk3Var.getScrollState() == 0 && xk3Var.a.getChildCount() > 0 && xk3Var.a.getLayoutManager() != null) {
                    if (xk3Var.s == 0 && yk3Var.x3() && xk3Var.w == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float f = yk3Var.O;
                    b86 b86Var = (b86) xk3Var.a.getLayoutManager();
                    View view = null;
                    int i2 = Integer.MAX_VALUE;
                    int i3 = -1;
                    for (int i4 = 0; i4 < xk3Var.a.getChildCount(); i4++) {
                        int S = RecyclerView.S(xk3Var.a.getChildAt(i4));
                        View childAt = xk3Var.a.getChildAt(i4);
                        if (S != -1 && childAt != null && childAt.getTop() < i2) {
                            i2 = childAt.getTop();
                            i3 = S;
                            view = childAt;
                        }
                    }
                    if (view != null) {
                        float top = view.getTop() - xk3Var.a.getPaddingTop();
                        if (yk3Var.L) {
                            f = 0.0f;
                        }
                        if (xk3Var.a.getScrollState() != 1) {
                            if (z && i3 == 0 && ((xk3Var.a.getPaddingTop() - view.getTop()) - view.getMeasuredHeight()) + f < 0.0f) {
                                top = f;
                            } else {
                                i = i3;
                            }
                            b86Var.g1(i, (int) top);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                xk3Var.d.S(xk3Var.J);
                xk3Var.L.R = true;
                uk3 uk3Var2 = xk3Var.a;
                uk3Var2.k3 = true;
                xk3Var.I = false;
                uk3Var2.invalidate();
                return;
        }
    }
}
