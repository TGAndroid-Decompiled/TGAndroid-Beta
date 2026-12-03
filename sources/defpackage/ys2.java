package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class ys2 extends qh0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (xs2 xs2Var : this.i.values()) {
            xs2Var.a.d(xs2Var.b);
        }
    }

    @Override
    public final void g() {
        for (xs2 xs2Var : this.i.values()) {
            xs2Var.a.f(xs2Var.b);
        }
    }

    @Override
    public void k() {
        for (xs2 xs2Var : this.i.values()) {
            xs2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (xs2 xs2Var : hashMap.values()) {
            qh0 qh0Var = xs2Var.a;
            ws2 ws2Var = xs2Var.c;
            qh0Var.p(xs2Var.b);
            qh0Var.s(ws2Var);
            qh0Var.r(ws2Var);
        }
        hashMap.clear();
    }

    public abstract t37 u(Integer num, t37 t37Var);

    public abstract void x(Integer num, qh0 qh0Var, wxb wxbVar);

    public final void y(final Integer num, qh0 qh0Var) {
        HashMap hashMap = this.i;
        v2f.f(!hashMap.containsKey(num));
        ?? r1 = new u37() {
            @Override
            public final void a(qh0 qh0Var2, wxb wxbVar) {
                ys2.this.x(num, qh0Var2, wxbVar);
            }
        };
        ws2 ws2Var = new ws2(this, num);
        hashMap.put(num, new xs2(qh0Var, r1, ws2Var));
        Handler handler = this.j;
        handler.getClass();
        qh0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = ws2Var;
        ((CopyOnWriteArrayList) qh0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = qh0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = ws2Var;
        copyOnWriteArrayList.add(obj2);
        ol8 ol8Var = this.g;
        ol8Var.getClass();
        lc3 lc3Var = this.h;
        lc3Var.getClass();
        qh0Var.l(r1, ol8Var, lc3Var);
        if (this.b.isEmpty()) {
            qh0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
