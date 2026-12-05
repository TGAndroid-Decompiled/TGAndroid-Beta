package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class xj4 extends sd9 {
    public final ek4 c;

    public xj4(ek4 ek4Var) {
        this.c = ek4Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        ek4 ek4Var = this.c;
        ArrayList arrayList = ek4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!ek4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        boolean z2;
        if (ue9Var.f == 0) {
            mh3 mh3Var = (mh3) ue9Var.a;
            ek4 ek4Var = this.c;
            e97 e97Var = (e97) ek4Var.f.get(i);
            mh3Var.P = ek4Var.q0;
            mh3Var.e0(e97.B0(e97Var.k), e97Var, e97Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            mh3Var.t2 = z;
            if (mh3Var.getMessage() != null && mh3Var.getMessage().f1() == e97Var.f1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            mh3Var.getViewTreeObserver().addOnPreDrawListener(new a52(this, mh3Var, e97Var, z2, (byte) 1));
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new q95(viewGroup.getContext(), null);
                r2.setText(ag6.M0(2131745428, null));
                return wx6.h(r2, r2, -1, -2);
            }
            ?? vn4Var = new vn4(viewGroup.getContext(), null);
            vn4Var.setIsSingleCell(true);
            vn4Var.setViewType(1);
            kn3Var = vn4Var;
        } else {
            kn3Var = new kn3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = kn3Var;
        return wx6.h(r2, r2, -1, -2);
    }
}
