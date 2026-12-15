package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class wpa extends og9 {
    public final qpa a;

    public wpa(qpa qpaVar) {
        this.a = qpaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        boolean z;
        boolean z2;
        if (view instanceof tsa) {
            tsa tsaVar = (tsa) view;
            qpa qpaVar = this.a;
            qpaVar.n.getClass();
            int T = RecyclerView.T(tsaVar);
            int i = qpaVar.r.J;
            boolean z3 = true;
            if (T < i) {
                z = true;
            } else {
                z = false;
            }
            tsaVar.b0 = z;
            int i2 = T % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tsaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            tsaVar.a0 = z3;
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
