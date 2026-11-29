package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class x04 extends ga9 {
    public final t34 a;

    public x04(t34 t34Var) {
        this.a = t34Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        int S = RecyclerView.S(view);
        t34 t34Var = this.a;
        aa9 adapter = t34Var.i0.getAdapter();
        y24 y24Var = t34Var.o0;
        int i = 0;
        if (adapter == y24Var && S == y24Var.J) {
            rect.set(0, 0, 0, 0);
            return;
        }
        if (S == 0) {
            y24Var.getClass();
        }
        rect.left = 0;
        rect.bottom = 0;
        rect.top = hm.L(2.0f);
        z24 z24Var = t34Var.j0;
        y24Var.getClass();
        if (!z24Var.C1(S)) {
            i = hm.L(2.0f);
        }
        rect.right = i;
    }
}
