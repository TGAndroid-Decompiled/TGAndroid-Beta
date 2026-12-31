package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class xv5 extends qb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final bw5 n;

    public xv5(bw5 bw5Var, Context context) {
        this.n = bw5Var;
        this.c = context;
    }

    @Override
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof ax5) {
            ((ax5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (rc9Var.f != 2) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        try {
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new qy2(this, str, (byte) 1), 200L, 300L);
    }

    @Override
    public final int b() {
        if (this.h) {
            return this.d.size();
        }
        return this.n.w.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (!this.h) {
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return 2;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void f() {
        int i;
        super.f();
        bw5 bw5Var = this.n;
        xv5 xv5Var = bw5Var.s;
        if (xv5Var != null && !bw5Var.y) {
            int b = xv5Var.b();
            r5b r5bVar = bw5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            r5bVar.setVisibility(i);
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        rv2 rv2Var;
        CharSequence charSequence;
        if (rc9Var.f == 0) {
            ax5 ax5Var = (ax5) rc9Var.a;
            boolean z = this.h;
            bw5 bw5Var = this.n;
            if (z) {
                rv2Var = (rv2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                rv2Var = (rv2) bw5Var.w.get(i - 2);
                charSequence = null;
            }
            ax5Var.a(rv2Var, charSequence);
            boolean containsKey = bw5Var.H.containsKey(rv2Var.b);
            xg2 xg2Var = ax5Var.e;
            if (xg2Var != null) {
                xg2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        rre rreVar;
        Context context = this.c;
        if (i == 1) {
            rre rreVar2 = new rre(context);
            int i2 = ave.A6;
            rreVar2.g(i2, i2);
            rreVar2.u(rf6.M0(2131744950, null), "", false, 2131232380, false);
            rreVar = rreVar2;
        } else if (i == 2) {
            rreVar = new iga(context, (dd8) null);
        } else {
            rreVar = new ax5(context, true);
        }
        return new rc9(rreVar);
    }
}
