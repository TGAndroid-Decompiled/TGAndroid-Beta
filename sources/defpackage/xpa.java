package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xpa extends pg9 {
    public final rpa a;

    public xpa(rpa rpaVar) {
        this.a = rpaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        boolean z;
        boolean z2;
        if (view instanceof usa) {
            usa usaVar = (usa) view;
            rpa rpaVar = this.a;
            rpaVar.n.getClass();
            int T = RecyclerView.T(usaVar);
            int i = rpaVar.r.J;
            boolean z3 = true;
            if (T < i) {
                z = true;
            } else {
                z = false;
            }
            usaVar.b0 = z;
            int i2 = T % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            usaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            usaVar.a0 = z3;
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
