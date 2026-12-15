package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class wc5 extends lg9 {
    public final sf5 a;

    public wc5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        int i;
        int T = RecyclerView.T(view);
        if (T >= 0) {
            rect.setEmpty();
            nf5 nf5Var = this.a.E1;
            int i2 = nf5Var.H;
            if (T >= i2 && T < nf5Var.I) {
                int i3 = T - i2;
                if (sf5.q5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = bm.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = bm.M(2.0f);
                } else {
                    rect.left = bm.M(1.0f);
                }
            }
        }
    }
}
