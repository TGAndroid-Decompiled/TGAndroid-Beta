package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xi4 extends oa {
    public final yi4 d;

    public xi4(yi4 yi4Var) {
        this.d = yi4Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final gi9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((cj4) this.d.V1.get(i)).a;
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
    public final void m(int i, int i2) {
        F().m(i + 1, i2);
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
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        int i2;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        ArrayList arrayList = this.d.V1;
        cj4 cj4Var = (cj4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((cj4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((ej4) view).e(cj4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                ti4 ti4Var = (ti4) view;
                ti4Var.a.setText(wi6.M0(2131751670, null));
                if (ti4Var.c != z) {
                    ti4Var.c = z;
                    ti4Var.setWillNotDraw(!z);
                }
            }
        } else {
            wxb wxbVar = (wxb) view;
            if (i3 == 6) {
                wxbVar.setFixedSize(0);
                wxbVar.setText(cj4Var.d);
                return;
            }
            wxbVar.setFixedSize(12);
            wxbVar.setText("");
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wxbVar;
        yi4 yi4Var = this.d;
        if (i == 8) {
            wxbVar = new ti4(yi4Var.getContext());
            r1c.h(p0c.b5, null, wxbVar);
        } else if (i == 7) {
            wi4 wi4Var = new wi4(this, yi4Var.getContext(), yi4Var.a, yi4Var.P1.a);
            r1c.h(p0c.b5, null, wi4Var);
            wxbVar = wi4Var;
        } else if (i != 6 && i != 3) {
            wxbVar = new kd(yi4Var, yi4Var.getContext());
        } else {
            wxbVar = new wxb(yi4Var.getContext());
            r1c.h(p0c.U6, null, wxbVar);
        }
        return new cj9(wxbVar);
    }
}
