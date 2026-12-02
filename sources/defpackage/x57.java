package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class x57 extends zc9 {
    public final y57 a;

    public x57(y57 y57Var) {
        this.a = y57Var;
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
        z57 z57Var = this.a.j3;
        if (layoutManager == z57Var.d && (S = RecyclerView.S(view)) != 0 && !z57Var.f.N()) {
            if (z57Var.f.I() == null && z57Var.f.V == null) {
                rect.top = ol.M(2.0f);
            } else {
                S--;
                s57 s57Var = z57Var.d;
                s57Var.z1();
                if (S > s57Var.U) {
                    rect.top = ol.M(2.0f);
                }
            }
            if (!z57Var.d.C1(S)) {
                i = ol.M(2.0f);
            }
            rect.right = i;
        }
    }
}
