package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class xpa extends og9 {
    public final qpa a;
    public final qsa b;

    public xpa(qsa qsaVar, qpa qpaVar) {
        this.b = qsaVar;
        this.a = qpaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        boolean z;
        boolean z2;
        qpa qpaVar = this.a;
        int i = 0;
        if (qpaVar.h.getAdapter() == this.b.R) {
            int T = RecyclerView.T(view);
            rect.left = 0;
            rect.bottom = 0;
            rpa rpaVar = qpaVar.x;
            rpaVar.z1();
            if (T <= rpaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            if (!qpaVar.x.C1(T)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof tsa) {
            tsa tsaVar = (tsa) view;
            qpaVar.h.getClass();
            int T2 = RecyclerView.T(tsaVar);
            int i2 = qpaVar.x.J;
            boolean z3 = true;
            if (T2 < i2) {
                z = true;
            } else {
                z = false;
            }
            tsaVar.b0 = z;
            int i3 = T2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            tsaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            tsaVar.a0 = z3;
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
