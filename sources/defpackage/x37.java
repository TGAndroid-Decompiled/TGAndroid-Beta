package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class x37 extends ga9 {
    public final y37 a;

    public x37(y37 y37Var) {
        this.a = y37Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        int S;
        int i = 0;
        rect.left = 0;
        rect.right = 0;
        rect.top = 0;
        rect.bottom = 0;
        ia9 layoutManager = recyclerView.getLayoutManager();
        z37 z37Var = this.a.j3;
        if (layoutManager == z37Var.d && (S = RecyclerView.S(view)) != 0 && !z37Var.f.N()) {
            if (z37Var.f.I() == null && z37Var.f.V == null) {
                rect.top = hm.L(2.0f);
            } else {
                S--;
                s37 s37Var = z37Var.d;
                s37Var.z1();
                if (S > s37Var.U) {
                    rect.top = hm.L(2.0f);
                }
            }
            if (!z37Var.d.C1(S)) {
                i = hm.L(2.0f);
            }
            rect.right = i;
        }
    }
}
