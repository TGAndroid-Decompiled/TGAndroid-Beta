package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class zv5 extends kc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final cw5 n;

    public zv5(cw5 cw5Var, Context context) {
        this.n = cw5Var;
        this.c = context;
    }

    @Override
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof hx5) {
            ((hx5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f != 2) {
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
            ue4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new f03(this, str, (byte) 1), 200L, 300L);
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
        cw5 cw5Var = this.n;
        zv5 zv5Var = cw5Var.s;
        if (zv5Var != null && !cw5Var.y) {
            int b = zv5Var.b();
            s8b s8bVar = cw5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            s8bVar.setVisibility(i);
        }
    }

    @Override
    public final void t(od9 od9Var, int i) {
        fx2 fx2Var;
        CharSequence charSequence;
        if (od9Var.f == 0) {
            hx5 hx5Var = (hx5) od9Var.a;
            boolean z = this.h;
            cw5 cw5Var = this.n;
            if (z) {
                fx2Var = (fx2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                fx2Var = (fx2) cw5Var.w.get(i - 2);
                charSequence = null;
            }
            hx5Var.a(fx2Var, charSequence);
            boolean containsKey = cw5Var.E.containsKey(fx2Var.b);
            di2 di2Var = hx5Var.e;
            if (di2Var != null) {
                di2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        pqb pqbVar;
        Context context = this.c;
        if (i == 1) {
            pqb pqbVar2 = new pqb(context);
            int i2 = wtb.G6;
            pqbVar2.g(i2, i2);
            pqbVar2.u(of6.M0(2131745142, null), "", false, 2131232373, false);
            pqbVar = pqbVar2;
        } else if (i == 2) {
            pqbVar = new eia(context, (cn9) null);
        } else {
            pqbVar = new hx5(context, true);
        }
        return new od9(pqbVar);
    }
}
