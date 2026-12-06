package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class w47 {
    public final cn8 a;
    public final pc3 b;
    public final h94 f;
    public final ic3 i;
    public final oob j;
    public boolean l;
    public zra k = new zra();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public w47(h94 h94Var, ic3 ic3Var, oob oobVar, cn8 cn8Var, pc3 pc3Var) {
        this.a = cn8Var;
        this.b = pc3Var;
        this.f = h94Var;
        this.i = ic3Var;
        this.j = oobVar;
    }

    public final uzb a(int i, ArrayList arrayList, zra zraVar) {
        if (!arrayList.isEmpty()) {
            this.k = zraVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                v47 v47Var = (v47) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    v47 v47Var2 = (v47) arrayList2.get(i2 - 1);
                    v47Var.d = v47Var2.a.o.e.o() + v47Var2.d;
                    v47Var.e = false;
                    v47Var.c.clear();
                } else {
                    v47Var.d = 0;
                    v47Var.e = false;
                    v47Var.c.clear();
                }
                int o = v47Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((v47) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, v47Var);
                this.e.put(v47Var.b, v47Var);
                if (this.l) {
                    e(v47Var);
                    if (this.d.isEmpty()) {
                        this.h.add(v47Var);
                    } else {
                        u47 u47Var = (u47) this.g.get(v47Var);
                        if (u47Var != null) {
                            u47Var.a.d(u47Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final uzb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return uzb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            v47 v47Var = (v47) arrayList.get(i2);
            v47Var.d = i;
            i += v47Var.a.o.e.o();
        }
        return new ln8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            v47 v47Var = (v47) it.next();
            if (v47Var.c.isEmpty()) {
                u47 u47Var = (u47) this.g.get(v47Var);
                if (u47Var != null) {
                    u47Var.a.d(u47Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(v47 v47Var) {
        if (v47Var.e && v47Var.c.isEmpty()) {
            u47 u47Var = (u47) this.g.remove(v47Var);
            u47Var.getClass();
            t47 t47Var = u47Var.c;
            uh0 uh0Var = u47Var.a;
            uh0Var.p(u47Var.b);
            uh0Var.s(t47Var);
            uh0Var.r(t47Var);
            this.h.remove(v47Var);
        }
    }

    public final void e(v47 v47Var) {
        cq6 cq6Var = v47Var.a;
        ?? r1 = new k47() {
            @Override
            public final void a(uh0 uh0Var, uzb uzbVar) {
                oob oobVar = w47.this.f.h;
                oobVar.g(2);
                oobVar.h(22);
            }
        };
        t47 t47Var = new t47(this, v47Var);
        this.g.put(v47Var, new u47(cq6Var, r1, t47Var));
        Handler handler = new Handler(dkc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = t47Var;
        ((CopyOnWriteArrayList) cq6Var.c.d).add(obj);
        Handler handler2 = new Handler(dkc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = cq6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = t47Var;
        copyOnWriteArrayList.add(obj2);
        cq6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            v47 v47Var = (v47) arrayList.remove(i3);
            this.e.remove(v47Var.b);
            int i4 = -v47Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((v47) arrayList.get(i5)).d += i4;
            }
            v47Var.e = true;
            if (this.l) {
                d(v47Var);
            }
        }
    }
}
