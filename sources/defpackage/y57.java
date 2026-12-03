package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class y57 extends zc9 {
    public final z57 a;

    public y57(z57 z57Var) {
        this.a = z57Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        ad9 layoutManager = recyclerView.getLayoutManager();
        a67 a67Var = this.a.j3;
        if (layoutManager == a67Var.d && (S = RecyclerView.S(view)) != 0 && !a67Var.f.N()) {
            if (a67Var.f.I() == null && a67Var.f.V == null) {
                rect.top = pl.M(2.0f);
            } else {
                S--;
                t57 t57Var = a67Var.d;
                t57Var.z1();
                if (S > t57Var.U) {
                    rect.top = pl.M(2.0f);
                }
            }
            if (!a67Var.d.C1(S)) {
                i = pl.M(2.0f);
            }
            rect.right = i;
        }
    }
}
