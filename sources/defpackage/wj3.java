package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class wj3 extends ma {
    public final boolean d;
    public final rl3 e;

    public wj3(rl3 rl3Var, boolean z) {
        this.e = rl3Var;
        this.d = z;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final int b() {
        ArrayList arrayList;
        boolean z = this.d;
        rl3 rl3Var = this.e;
        if (z) {
            arrayList = rl3Var.H;
        } else {
            arrayList = rl3Var.y;
        }
        return arrayList.size();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        zj3 zj3Var = (zj3) ci9Var.a;
        zj3Var.b = i;
        boolean z = this.d;
        rl3 rl3Var = this.e;
        if (z) {
            zj3Var.setDialogId(((xj3) rl3Var.H.get(i)).c);
        } else {
            zj3Var.setDialogId(((xj3) rl3Var.y.get(i)).c);
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        zj3 zj3Var = new zj3(this.e, viewGroup.getContext());
        boolean z = this.d;
        zj3Var.R = z;
        if (z) {
            zj3Var.d(1.0f, 1.0f, 0.0f, false);
        }
        return new ci9(zj3Var);
    }
}
