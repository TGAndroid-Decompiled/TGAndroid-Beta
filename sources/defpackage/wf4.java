package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wf4 extends ka {
    public final xf4 d;

    public wf4(xf4 xf4Var) {
        this.d = xf4Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final r99 F() {
        return this.d.n1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.Z1.size();
    }

    @Override
    public final int d(int i) {
        return ((bg4) this.d.Z1.get(i)).a;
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
    public final void t(na9 na9Var, int i) {
        boolean z;
        int i2;
        int i3 = na9Var.f;
        View view = na9Var.a;
        ArrayList arrayList = this.d.Z1;
        bg4 bg4Var = (bg4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((bg4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((eg4) view).e(bg4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                tf4 tf4Var = (tf4) view;
                tf4Var.a.setText(sc6.M0(2131751671, null));
                if (tf4Var.c != z) {
                    tf4Var.c = z;
                    tf4Var.setWillNotDraw(!z);
                }
            }
        } else {
            xnb xnbVar = (xnb) view;
            if (i3 == 6) {
                xnbVar.setFixedSize(0);
                xnbVar.setText(bg4Var.d);
                return;
            }
            xnbVar.setFixedSize(12);
            xnbVar.setText("");
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View xnbVar;
        xf4 xf4Var = this.d;
        if (i == 8) {
            xnbVar = new tf4(xf4Var.getContext());
            nrb.h(pqb.h5, null, xnbVar);
        } else if (i == 7) {
            vf4 vf4Var = new vf4(this, xf4Var.getContext(), xf4Var.a, xf4Var.T1.a);
            nrb.h(pqb.h5, null, vf4Var);
            xnbVar = vf4Var;
        } else if (i != 6 && i != 3) {
            xnbVar = new yc(xf4Var, xf4Var.getContext());
        } else {
            xnbVar = new xnb(xf4Var.getContext());
            nrb.h(pqb.a7, null, xnbVar);
        }
        return new na9(xnbVar);
    }
}
