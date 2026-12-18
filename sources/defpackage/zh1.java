package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class zh1 extends gn9 {
    public final Context c;
    public int d;
    public int e;
    public int f;
    public int h;
    public final ci1 n;

    public zh1(ci1 ci1Var, Context context) {
        this.n = ci1Var;
        this.c = context;
        C(true);
    }

    public final void D(boolean z) {
        this.d = 0;
        ci1 ci1Var = this.n;
        ArrayList arrayList = ci1Var.t0;
        if (!arrayList.isEmpty()) {
            if (!ci1Var.v0) {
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
            return ((ug7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).m1;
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
            return ed2.c((ug7) arrayList.get((arrayList.size() - (i - this.f)) - 1)).ordinal();
        }
        ed2 ed2Var = ed2.a;
        return 4;
    }

    @Override
    public final void f() {
        D(true);
        try {
            super.f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void g(int i) {
        D(false);
        try {
            super.g(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        D(false);
        try {
            super.j(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        D(false);
        try {
            super.m(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        D(false);
        try {
            super.p(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        D(false);
        try {
            super.q(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.co9 r21, int r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh1.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        f6c f6cVar;
        jf2 jf2Var;
        int i2;
        View bf2Var;
        ci1 ci1Var = this.n;
        ArrayList arrayList = ci1Var.h;
        ed2 ed2Var = ed2.P[i];
        ed2 ed2Var2 = ed2.a;
        Context context = this.c;
        if (ed2Var == ed2Var2) {
            if (arrayList.isEmpty()) {
                i2 = ((e) ci1Var).currentAccount;
                bf2Var = new bf2(context, i2);
            } else {
                arrayList.remove(0);
                bf2Var = (View) arrayList.get(0);
            }
            bf2 bf2Var2 = (bf2) bf2Var;
            bf2Var2.setDelegate(new vh1(this));
            bf2Var2.setAllowAssistant(true);
            jf2Var = bf2Var;
        } else if (ed2Var.b()) {
            hn1 A = hn1.A(context, ed2Var, false, null);
            A.setAlwaysVisibleToUser(true);
            A.setDelegate(new xh1(this));
            jf2Var = A;
        } else if (ed2Var == ed2.c) {
            jf2Var = new mi2(context, null);
        } else if (ed2Var == ed2.s) {
            f6cVar = ((e) ci1Var).resourceProvider;
            jf2 jf2Var2 = new jf2(context, f6cVar);
            jf2Var2.setDelegate(new sud(this, (byte) 16));
            jf2Var = jf2Var2;
        } else {
            jf2Var = new ge2(context, null);
        }
        return ny6.g(jf2Var, jf2Var, -1, -2);
    }

    @Override
    public final void y(co9 co9Var) {
        View view = co9Var.a;
        if ((view instanceof bf2) || (view instanceof hn1)) {
            view.getViewTreeObserver().addOnPreDrawListener(new yh1(this, view, co9Var, (byte) 0));
        }
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            bf2Var.getMessageObject();
            bf2Var.setBackgroundDrawable(null);
            bf2Var.r3(true, false);
            bf2Var.setHighlighted(false);
        }
    }
}
