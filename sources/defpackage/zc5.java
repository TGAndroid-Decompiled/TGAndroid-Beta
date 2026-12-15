package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class zc5 extends pg9 {
    public final vf5 a;

    public zc5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        int i;
        int T = RecyclerView.T(view);
        if (T >= 0) {
            rect.setEmpty();
            qf5 qf5Var = this.a.E1;
            int i2 = qf5Var.H;
            if (T >= i2 && T < qf5Var.I) {
                int i3 = T - i2;
                if (vf5.q5) {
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
