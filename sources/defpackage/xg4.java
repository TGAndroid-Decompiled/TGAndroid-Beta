package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xg4 extends ka {
    public final yg4 d;

    public xg4(yg4 yg4Var) {
        this.d = yg4Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        if (i != 8 && i != 7) {
            return false;
        }
        return true;
    }

    public final bc9 F() {
        return this.d.j1.getAdapter();
    }

    @Override
    public final int b() {
        return this.d.V1.size();
    }

    @Override
    public final int d(int i) {
        return ((ch4) this.d.V1.get(i)).a;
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
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        int i2;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        ArrayList arrayList = this.d.V1;
        ch4 ch4Var = (ch4) arrayList.get(i);
        int i4 = i + 1;
        if (i4 < arrayList.size() && (i2 = ((ch4) arrayList.get(i4)).a) != 3 && i2 != 6) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 7) {
            ((gh4) view).e(ch4Var.m, z);
        } else if (i3 != 6 && i3 != 3) {
            if (i3 != 0 && i3 == 8) {
                tg4 tg4Var = (tg4) view;
                tg4Var.a.setText(ve6.M0(2131751671, null));
                if (tg4Var.c != z) {
                    tg4Var.c = z;
                    tg4Var.setWillNotDraw(!z);
                }
            }
        } else {
            lqb lqbVar = (lqb) view;
            if (i3 == 6) {
                lqbVar.setFixedSize(0);
                lqbVar.setText(ch4Var.d);
                return;
            }
            lqbVar.setFixedSize(12);
            lqbVar.setText("");
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View lqbVar;
        yg4 yg4Var = this.d;
        if (i == 8) {
            lqbVar = new tg4(yg4Var.getContext());
            aub.h(ctb.h5, null, lqbVar);
        } else if (i == 7) {
            wg4 wg4Var = new wg4(this, yg4Var.getContext(), yg4Var.a, yg4Var.P1.a);
            aub.h(ctb.h5, null, wg4Var);
            lqbVar = wg4Var;
        } else if (i != 6 && i != 3) {
            lqbVar = new yc(yg4Var, yg4Var.getContext());
        } else {
            lqbVar = new lqb(yg4Var.getContext());
            aub.h(ctb.a7, null, lqbVar);
        }
        return new yc9(lqbVar);
    }
}
