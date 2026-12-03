package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class xs2 extends ph0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (ws2 ws2Var : this.i.values()) {
            ws2Var.a.d(ws2Var.b);
        }
    }

    @Override
    public final void g() {
        for (ws2 ws2Var : this.i.values()) {
            ws2Var.a.f(ws2Var.b);
        }
    }

    @Override
    public void k() {
        for (ws2 ws2Var : this.i.values()) {
            ws2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (ws2 ws2Var : hashMap.values()) {
            ph0 ph0Var = ws2Var.a;
            vs2 vs2Var = ws2Var.c;
            ph0Var.p(ws2Var.b);
            ph0Var.s(vs2Var);
            ph0Var.r(vs2Var);
        }
        hashMap.clear();
    }

    public abstract r37 u(Integer num, r37 r37Var);

    public abstract void x(Integer num, ph0 ph0Var, wxb wxbVar);

    public final void y(final Integer num, ph0 ph0Var) {
        HashMap hashMap = this.i;
        v2f.f(!hashMap.containsKey(num));
        ?? r1 = new s37() {
            @Override
            public final void a(ph0 ph0Var2, wxb wxbVar) {
                xs2.this.x(num, ph0Var2, wxbVar);
            }
        };
        vs2 vs2Var = new vs2(this, num);
        hashMap.put(num, new ws2(ph0Var, r1, vs2Var));
        Handler handler = this.j;
        handler.getClass();
        ph0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = vs2Var;
        ((CopyOnWriteArrayList) ph0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = ph0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = vs2Var;
        copyOnWriteArrayList.add(obj2);
        nl8 nl8Var = this.g;
        nl8Var.getClass();
        kc3 kc3Var = this.h;
        kc3Var.getClass();
        ph0Var.l(r1, nl8Var, kc3Var);
        if (this.b.isEmpty()) {
            ph0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
