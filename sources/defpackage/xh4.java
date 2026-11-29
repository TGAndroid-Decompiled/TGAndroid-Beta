package defpackage;

import android.view.ViewGroup;
import java.util.ArrayList;
public final class xh4 extends t99 {
    public final fi4 c;

    public xh4(fi4 fi4Var) {
        this.c = fi4Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        fi4 fi4Var = this.c;
        ArrayList arrayList = fi4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!fi4Var.O ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (i >= this.c.f.size()) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        boolean z;
        boolean z2;
        if (xa9Var.f == 0) {
            xg3 xg3Var = (xg3) xa9Var.a;
            fi4 fi4Var = this.c;
            s67 s67Var = (s67) fi4Var.f.get(i);
            xg3Var.P = fi4Var.q0;
            xg3Var.f0(s67.B0(s67Var.k), s67Var, s67Var.k.date, false, false);
            if (i != b() - 1) {
                z = true;
            } else {
                z = false;
            }
            xg3Var.t2 = z;
            if (xg3Var.getMessage() != null && xg3Var.getMessage().e1() == s67Var.e1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            xg3Var.getViewTreeObserver().addOnPreDrawListener(new t42(this, xg3Var, s67Var, z2, (byte) 1));
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        um3 um3Var;
        ?? r2;
        if (i != 0) {
            if (i != 3) {
                r2 = new h75(viewGroup.getContext(), null);
                r2.setText(nd6.M0(2131745452, null));
                return ow6.h(r2, r2, -1, -2);
            }
            ?? xl4Var = new xl4(viewGroup.getContext(), null);
            xl4Var.setIsSingleCell(true);
            xl4Var.setViewType(1);
            um3Var = xl4Var;
        } else {
            um3Var = new um3((byte) 1, viewGroup.getContext(), true);
        }
        r2 = um3Var;
        return ow6.h(r2, r2, -1, -2);
    }
}
