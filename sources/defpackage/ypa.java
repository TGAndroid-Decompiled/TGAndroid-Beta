package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class ypa extends pg9 {
    public final rpa a;
    public final rsa b;

    public ypa(rsa rsaVar, rpa rpaVar) {
        this.b = rsaVar;
        this.a = rpaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        boolean z;
        boolean z2;
        rpa rpaVar = this.a;
        int i = 0;
        if (rpaVar.h.getAdapter() == this.b.R) {
            int T = RecyclerView.T(view);
            rect.left = 0;
            rect.bottom = 0;
            spa spaVar = rpaVar.x;
            spaVar.z1();
            if (T <= spaVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            if (!rpaVar.x.C1(T)) {
                i = bm.M(2.0f);
            }
            rect.right = i;
        } else if (view instanceof usa) {
            usa usaVar = (usa) view;
            rpaVar.h.getClass();
            int T2 = RecyclerView.T(usaVar);
            int i2 = rpaVar.x.J;
            boolean z3 = true;
            if (T2 < i2) {
                z = true;
            } else {
                z = false;
            }
            usaVar.b0 = z;
            int i3 = T2 % i2;
            if (i3 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            usaVar.W = z2;
            if (i3 != i2 - 1) {
                z3 = false;
            }
            usaVar.a0 = z3;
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
