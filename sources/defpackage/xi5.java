package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xi5 extends fo9 {
    public final ul5 a;

    public xi5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        int i;
        int U = RecyclerView.U(view);
        if (U >= 0) {
            rect.setEmpty();
            pl5 pl5Var = this.a.H1;
            int i2 = pl5Var.K;
            if (U >= i2 && U < pl5Var.L) {
                int i3 = U - i2;
                if (ul5.t5) {
                    i = 6;
                } else {
                    i = 2;
                }
                int i4 = i3 % i;
                if (i4 == 0) {
                    rect.right = cn.M(2.0f);
                } else if (i4 == i - 1) {
                    rect.left = cn.M(2.0f);
                } else {
                    rect.left = cn.M(1.0f);
                }
            }
        }
    }
}
