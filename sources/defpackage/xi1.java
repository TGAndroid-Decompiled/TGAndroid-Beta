package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class xi1 extends zo9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final aj1 n;

    public xi1(aj1 aj1Var, Context context) {
        this.n = aj1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        aj1 aj1Var = this.n;
        ArrayList arrayList = aj1Var.t0;
        if (!arrayList.isEmpty()) {
            if (!aj1Var.v0) {
                int i = this.d;
                this.d = i + 1;
                this.e = i;
            } else {
                this.e = -1;
            }
            int i2 = this.d;
            this.f = i2;
            int size = arrayList.size() + i2;
            this.d = size;
            this.h = size;
            return;
        }
        this.e = -1;
        this.f = -1;
        this.h = -1;
    }

    @Override
    public final int b() {
        return this.d;
    }

    @Override
    public final long c(int i) {
        if (i >= this.f && i < this.h) {
            ArrayList arrayList = this.n.t0;
            return ((fi7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
        } else if (i == this.e) {
            return 2L;
        } else {
            return 5L;
        }
    }

    @Override
    public final int d(int i) {
        if (i >= this.f && i < this.h) {
            ArrayList arrayList = this.n.t0;
            return fe2.c((fi7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).ordinal();
        }
        fe2 fe2Var = fe2.a;
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.vp9 r22, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi1.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        h8c h8cVar;
        ng2 ng2Var;
        int i2;
        View eg2Var;
        aj1 aj1Var = this.n;
        ArrayList arrayList = aj1Var.h;
        fe2 fe2Var = fe2.P[i];
        fe2 fe2Var2 = fe2.a;
        Context context = this.c;
        if (fe2Var == fe2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) aj1Var).currentAccount;
                eg2Var = new eg2(context, i2);
            } else {
                arrayList.remove(0);
                eg2Var = (View) arrayList.get(0);
            }
            eg2 eg2Var2 = (eg2) eg2Var;
            eg2Var2.setDelegate(new ti1(this));
            eg2Var2.setAllowAssistant(true);
            ng2Var = eg2Var;
        } else if (fe2Var.b()) {
            fo1 z = fo1.z(context, fe2Var, false, null);
            z.setAlwaysVisibleToUser(true);
            z.setDelegate(new vi1(this));
            ng2Var = z;
        } else if (fe2Var == fe2.c) {
            ng2Var = new qj2(context, null);
        } else if (fe2Var == fe2.s) {
            h8cVar = ((e) aj1Var).resourceProvider;
            ng2 ng2Var2 = new ng2(context, h8cVar);
            ng2Var2.setDelegate(new fxd(this, (byte) 16));
            ng2Var = ng2Var2;
        } else {
            ng2Var = new hf2(context, null);
        }
        return yz6.g(ng2Var, ng2Var, -1, -2);
    }

    @Override
    public final void y(vp9 vp9Var) {
        View view = vp9Var.a;
        if ((view instanceof eg2) || (view instanceof fo1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new wi1(this, view, vp9Var, (byte) 0));
        }
        if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            eg2Var.getMessageObject();
            eg2Var.setBackgroundDrawable(null);
            eg2Var.z3(true, false);
            eg2Var.setHighlighted(false);
        }
    }
}
