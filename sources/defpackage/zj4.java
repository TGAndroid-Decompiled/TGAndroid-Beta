package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class zj4 extends be9 {
    public final gk4 c;

    public zj4(gk4 gk4Var) {
        this.c = gk4Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        gk4 gk4Var = this.c;
        ArrayList arrayList = gk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!gk4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        boolean z;
        boolean z2;
        if (ef9Var.f == 0) {
            sh3 sh3Var = (sh3) ef9Var.a;
            gk4 gk4Var = this.c;
            k97 k97Var = (k97) gk4Var.f.get(i);
            sh3Var.O = gk4Var.q0;
            sh3Var.e0(k97.B0(k97Var.k), k97Var, k97Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            sh3Var.s2 = z;
            if (sh3Var.getMessage() != null && sh3Var.getMessage().f1() == k97Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            sh3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, sh3Var, k97Var, z2, (byte) 1));
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        qn3 qn3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new w95(viewGroup.getContext(), null);
                r2.setText(fg6.M0(2131745429, null));
                return ez6.h(r2, r2, -1, -2);
            }
            ?? wn4Var = new wn4(viewGroup.getContext(), null);
            wn4Var.setIsSingleCell(true);
            wn4Var.setViewType(1);
            qn3Var = wn4Var;
        } else {
            qn3Var = new qn3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = qn3Var;
        return ez6.h(r2, r2, -1, -2);
    }
}
