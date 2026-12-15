package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class zpa extends rg9 {
    public final tpa a;

    public zpa(tpa tpaVar) {
        this.a = tpaVar;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        boolean z;
        boolean z2;
        if (view instanceof wsa) {
            wsa wsaVar = (wsa) view;
            tpa tpaVar = this.a;
            tpaVar.n.getClass();
            int T = RecyclerView.T(wsaVar);
            int i = tpaVar.r.J;
            boolean z3 = true;
            if (T < i) {
                z = true;
            } else {
                z = false;
            }
            wsaVar.b0 = z;
            int i2 = T % i;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            wsaVar.W = z2;
            if (i2 != i - 1) {
                z3 = false;
            }
            wsaVar.a0 = z3;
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
