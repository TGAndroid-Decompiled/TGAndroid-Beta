package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class xu2 extends ni0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override
    public final void e() {
        for (wu2 wu2Var : this.i.values()) {
            wu2Var.a.d(wu2Var.b);
        }
    }

    @Override
    public final void g() {
        for (wu2 wu2Var : this.i.values()) {
            wu2Var.a.f(wu2Var.b);
        }
    }

    @Override
    public void k() {
        for (wu2 wu2Var : this.i.values()) {
            wu2Var.a.k();
        }
    }

    @Override
    public void q() {
        HashMap hashMap = this.i;
        for (wu2 wu2Var : hashMap.values()) {
            ni0 ni0Var = wu2Var.a;
            vu2 vu2Var = wu2Var.c;
            ni0Var.p(wu2Var.b);
            ni0Var.s(vu2Var);
            ni0Var.r(vu2Var);
        }
        hashMap.clear();
    }

    public abstract sb7 u(Integer num, sb7 sb7Var);

    public abstract void x(Integer num, ni0 ni0Var, uac uacVar);

    public final void y(final Integer num, ni0 ni0Var) {
        HashMap hashMap = this.i;
        nif.f(!hashMap.containsKey(num));
        ?? r1 = new tb7() {
            @Override
            public final void a(ni0 ni0Var2, uac uacVar) {
                xu2.this.x(num, ni0Var2, uacVar);
            }
        };
        vu2 vu2Var = new vu2(this, num);
        hashMap.put(num, new wu2(ni0Var, r1, vu2Var));
        Handler handler = this.j;
        handler.getClass();
        ni0Var.getClass();
        ?? obj = new Object();
        obj.a = handler;
        obj.b = vu2Var;
        ((CopyOnWriteArrayList) ni0Var.c.d).add(obj);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = ni0Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = vu2Var;
        copyOnWriteArrayList.add(obj2);
        wv8 wv8Var = this.g;
        wv8Var.getClass();
        ve3 ve3Var = this.h;
        ve3Var.getClass();
        ni0Var.l(r1, wv8Var, ve3Var);
        if (this.b.isEmpty()) {
            ni0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
