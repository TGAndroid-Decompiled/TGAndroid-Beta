package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class yv2 extends nj0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (xv2 xv2Var : this.i.values()) {
            xv2Var.a.d(xv2Var.b);
        }
    }

    @Override
    public final void g() {
        for (xv2 xv2Var : this.i.values()) {
            xv2Var.a.f(xv2Var.b);
        }
    }

    @Override
    public void k() {
        for (xv2 xv2Var : this.i.values()) {
            xv2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (xv2 xv2Var : hashMap.values()) {
            nj0 nj0Var = xv2Var.a;
            wv2 wv2Var = xv2Var.c;
            nj0Var.p(xv2Var.b);
            nj0Var.s(wv2Var);
            nj0Var.r(wv2Var);
        }
        hashMap.clear();
    }

    public abstract qc7 u(Integer num, qc7 qc7Var);

    public abstract void x(Integer num, nj0 nj0Var, lbc lbcVar);

    public final void y(final Integer num, nj0 nj0Var) {
        HashMap hashMap = this.i;
        tjf.f(!hashMap.containsKey(num));
        ?? r1 = new rc7() {
            @Override
            public final void a(nj0 nj0Var2, lbc lbcVar) {
                yv2.this.x(num, nj0Var2, lbcVar);
            }
        };
        wv2 wv2Var = new wv2(this, num);
        hashMap.put(num, new xv2(nj0Var, r1, wv2Var));
        Handler handler = this.j;
        handler.getClass();
        nj0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = wv2Var;
        ((CopyOnWriteArrayList) nj0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = nj0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = wv2Var;
        copyOnWriteArrayList.add(obj2);
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        wf3 wf3Var = this.h;
        wf3Var.getClass();
        nj0Var.l(r1, jw8Var, wf3Var);
        if (this.b.isEmpty()) {
            nj0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
