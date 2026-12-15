package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class yi4 extends oa {
    public final zi4 d;

    public yi4(zi4 zi4Var) {
        this.d = zi4Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final ig9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((dj4) this.d.V1.get(i)).a;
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
    public final void t(eh9 eh9Var, int i) {
        boolean z;
        int i2;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        ArrayList arrayList = this.d.V1;
        dj4 dj4Var = (dj4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((dj4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((gj4) view).e(dj4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                vi4 vi4Var = (vi4) view;
                vi4Var.a.setText(hi6.M0(2131751673, null));
                if (vi4Var.c != z) {
                    vi4Var.c = z;
                    vi4Var.setWillNotDraw(!z);
                }
            }
        } else {
            mvb mvbVar = (mvb) view;
            if (i3 == 6) {
                mvbVar.setFixedSize(0);
                mvbVar.setText(dj4Var.d);
                return;
            }
            mvbVar.setFixedSize(12);
            mvbVar.setText("");
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View mvbVar;
        zi4 zi4Var = this.d;
        if (i == 8) {
            mvbVar = new vi4(zi4Var.getContext());
            ezb.h(cyb.b5, null, mvbVar);
        } else if (i == 7) {
            xi4 xi4Var = new xi4(this, zi4Var.getContext(), zi4Var.a, zi4Var.P1.a);
            ezb.h(cyb.b5, null, xi4Var);
            mvbVar = xi4Var;
        } else if (i != 6 && i != 3) {
            mvbVar = new kd(zi4Var, zi4Var.getContext());
        } else {
            mvbVar = new mvb(zi4Var.getContext());
            ezb.h(cyb.U6, null, mvbVar);
        }
        return new eh9(mvbVar);
    }
}
