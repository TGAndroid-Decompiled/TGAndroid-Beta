package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wg4 extends ka {
    public final xg4 d;

    public wg4(xg4 xg4Var) {
        this.d = xg4Var;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final yb9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((bh4) this.d.V1.get(i)).a;
    }

    @Override
    public final void f() {
        F().f();
    }

    @Override
    public final void g(int i) {
        F().g(i + 1);
    }

    @Override
    public final void j(int i, int i2) {
        F().j(i + 1, i2);
    }

    @Override
    public final void l(int i, int i2) {
        F().l(i + 1, i2);
    }

    @Override
    public final void n(int i, int i2, Object obj) {
        F().n(i + 1, i2, obj);
    }

    @Override
    public final void p(int i, int i2) {
        F().p(i + 1, i2);
    }

    @Override
    public final void q(int i, int i2) {
        F().q(i + 1, i2);
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        int i2;
        int i3 = vc9Var.f;
        View view = vc9Var.a;
        ArrayList arrayList = this.d.V1;
        bh4 bh4Var = (bh4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((bh4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((fh4) view).e(bh4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                sg4 sg4Var = (sg4) view;
                sg4Var.a.setText(ue6.M0(2131751671, null));
                if (sg4Var.c != z) {
                    sg4Var.c = z;
                    sg4Var.setWillNotDraw(!z);
                }
            }
        } else {
            iqb iqbVar = (iqb) view;
            if (i3 == 6) {
                iqbVar.setFixedSize(0);
                iqbVar.setText(bh4Var.d);
                return;
            }
            iqbVar.setFixedSize(12);
            iqbVar.setText("");
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View iqbVar;
        xg4 xg4Var = this.d;
        if (i == 8) {
            iqbVar = new sg4(xg4Var.getContext());
            xtb.h(zsb.h5, null, iqbVar);
        } else if (i == 7) {
            vg4 vg4Var = new vg4(this, xg4Var.getContext(), xg4Var.a, xg4Var.P1.a);
            xtb.h(zsb.h5, null, vg4Var);
            iqbVar = vg4Var;
        } else if (i != 6 && i != 3) {
            iqbVar = new yc(xg4Var, xg4Var.getContext());
        } else {
            iqbVar = new iqb(xg4Var.getContext());
            xtb.h(zsb.a7, null, iqbVar);
        }
        return new vc9(iqbVar);
    }
}
