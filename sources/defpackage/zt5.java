package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
public final class zt5 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public Timer f;
    public boolean h;
    public final cu5 n;

    public zt5(cu5 cu5Var, Context context) {
        this.n = cu5Var;
        this.c = context;
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof hv5) {
            ((hv5) view).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f != 2) {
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
            fd4.g(e, true);
        }
        if (str == null) {
            this.d.clear();
            this.e.clear();
            f();
            return;
        }
        Timer timer2 = new Timer();
        this.f = timer2;
        timer2.schedule(new oz2(this, str, (byte) 1), 200L, 300L);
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
        cu5 cu5Var = this.n;
        zt5 zt5Var = cu5Var.s;
        if (zt5Var != null && !cu5Var.y) {
            int b = zt5Var.b();
            v5b v5bVar = cu5Var.r;
            if (b == 2) {
                i = 0;
            } else {
                i = 4;
            }
            v5bVar.setVisibility(i);
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        ow2 ow2Var;
        CharSequence charSequence;
        if (xa9Var.f == 0) {
            hv5 hv5Var = (hv5) xa9Var.a;
            boolean z = this.h;
            cu5 cu5Var = this.n;
            if (z) {
                ow2Var = (ow2) this.d.get(i);
                charSequence = (CharSequence) this.e.get(i);
            } else {
                ow2Var = (ow2) cu5Var.w.get(i - 2);
                charSequence = null;
            }
            hv5Var.a(ow2Var, charSequence);
            boolean containsKey = cu5Var.E.containsKey(ow2Var.b);
            vh2 vh2Var = hv5Var.e;
            if (vh2Var != null) {
                vh2Var.a(containsKey, false);
            }
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        tnb tnbVar;
        Context context = this.c;
        if (i == 1) {
            tnb tnbVar2 = new tnb(context);
            int i2 = brb.G6;
            tnbVar2.g(i2, i2);
            tnbVar2.u(nd6.M0(2131745123, null), "", false, 2131232371, false);
            tnbVar = tnbVar2;
        } else if (i == 2) {
            tnbVar = new kfa(context, (mk9) null);
        } else {
            tnbVar = new hv5(context, true);
        }
        return new xa9(tnbVar);
    }
}
