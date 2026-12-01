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
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final cc9 F() {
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
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        int i2;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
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
            nqb nqbVar = (nqb) view;
            if (i3 == 6) {
                nqbVar.setFixedSize(0);
                nqbVar.setText(bh4Var.d);
                return;
            }
            nqbVar.setFixedSize(12);
            nqbVar.setText("");
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View nqbVar;
        xg4 xg4Var = this.d;
        if (i == 8) {
            nqbVar = new sg4(xg4Var.getContext());
            cub.h(etb.h5, null, nqbVar);
        } else if (i == 7) {
            vg4 vg4Var = new vg4(this, xg4Var.getContext(), xg4Var.a, xg4Var.P1.a);
            cub.h(etb.h5, null, vg4Var);
            nqbVar = vg4Var;
        } else if (i != 6 && i != 3) {
            nqbVar = new yc(xg4Var, xg4Var.getContext());
        } else {
            nqbVar = new nqb(xg4Var.getContext());
            cub.h(etb.a7, null, nqbVar);
        }
        return new zc9(nqbVar);
    }
}
