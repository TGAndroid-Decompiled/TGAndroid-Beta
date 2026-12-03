package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class w57 extends yc9 {
    public final x57 a;

    public w57(x57 x57Var) {
        this.a = x57Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ld9 ld9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        zc9 layoutManager = recyclerView.getLayoutManager();
        y57 y57Var = this.a.j3;
        if (layoutManager == y57Var.d && (S = RecyclerView.S(view)) != 0 && !y57Var.f.N()) {
            if (y57Var.f.I() == null && y57Var.f.V == null) {
                rect.top = ol.M(2.0f);
            } else {
                S--;
                r57 r57Var = y57Var.d;
                r57Var.z1();
                if (S > r57Var.U) {
                    rect.top = ol.M(2.0f);
                }
            }
            if (!y57Var.d.C1(S)) {
                i = ol.M(2.0f);
            }
            rect.right = i;
        }
    }
}
