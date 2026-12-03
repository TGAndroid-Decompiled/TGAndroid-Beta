package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class w14 extends zc9 {
    public final s44 a;

    public w14(s44 s44Var) {
        this.a = s44Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        int S = RecyclerView.S(view);
        s44 s44Var = this.a;
        sc9 adapter = s44Var.i0.getAdapter();
        x34 x34Var = s44Var.o0;
        int i = 0;
        if (adapter == x34Var && S == x34Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            x34Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = pl.M(2.0f);
        y34 y34Var = s44Var.j0;
        x34Var.getClass();
        if (!y34Var.C1(S)) {
            i = pl.M(2.0f);
        }
        rect.right = i;
    }
}
