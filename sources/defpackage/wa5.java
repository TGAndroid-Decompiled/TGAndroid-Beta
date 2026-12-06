package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class wa5 extends oe9 {
    public final td5 a;

    public wa5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        int i;
        int S = RecyclerView.S(view);
        if (S >= 0) {
            rect.setEmpty();
            od5 od5Var = this.a.E1;
            int i2 = od5Var.H;
            if (S >= i2 && S < od5Var.I) {
                int i3 = S - i2;
                if (td5.q5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = ul.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = ul.M(2.0f);
                } else {
                    rect.left = ul.M(1.0f);
                }
            }
        }
    }
}
