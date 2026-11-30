package defpackage;

import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class z92 extends k99 {
    public final aa2 c;

    public z92(aa2 aa2Var) {
        this.c = aa2Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.i3.O.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i <= this.c.i3.O.size()) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        aa2 aa2Var = this.c;
        ba2 ba2Var = aa2Var.i3;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                if (i2 == 2) {
                    ((xnb) view).setText(sc6.M0(2131743290, null));
                    return;
                }
                return;
            }
            TLRPC.TL_username tL_username = (TLRPC.TL_username) ba2Var.O.get(i - 1);
            te1 te1Var = (te1) view;
            if (te1Var.I) {
                ba2Var.P = null;
            }
            if (i >= ba2Var.O.size()) {
                z = false;
            }
            te1Var.a(tL_username, z, false, 0L);
            if (tL_username != null && tL_username.editable) {
                ba2Var.P = te1Var;
                return;
            }
            return;
        }
        kg5 kg5Var = (kg5) view;
        nrb.h(pqb.d6, aa2Var.o2, kg5Var);
        kg5Var.setText(sc6.M0(2131743291, null));
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        aa2 aa2Var = this.c;
        kqb kqbVar = aa2Var.o2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return new na9(new xnb(12, kqbVar, aa2Var.getContext()));
            }
            return new na9(new pe1(this, aa2Var.getContext(), kqbVar));
        }
        return new na9(new kg5(aa2Var.getContext(), kqbVar));
    }
}
