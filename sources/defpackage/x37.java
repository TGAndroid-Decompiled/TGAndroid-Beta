package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class x37 {
    public final sl8 a;
    public final fb3 b;
    public final o84 f;
    public final ua3 i;
    public final zjb j;
    public boolean l;
    public fna k = new fna();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public x37(o84 o84Var, ua3 ua3Var, zjb zjbVar, sl8 sl8Var, fb3 fb3Var) {
        this.a = sl8Var;
        this.b = fb3Var;
        this.f = o84Var;
        this.i = ua3Var;
        this.j = zjbVar;
    }

    public final zye a(int i, ArrayList arrayList, fna fnaVar) {
        if (!arrayList.isEmpty()) {
            this.k = fnaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                w37 w37Var = (w37) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    w37 w37Var2 = (w37) arrayList2.get(i2 - 1);
                    w37Var.d = w37Var2.a.o.e.o() + w37Var2.d;
                    w37Var.e = false;
                    w37Var.c.clear();
                } else {
                    w37Var.d = 0;
                    w37Var.e = false;
                    w37Var.c.clear();
                }
                int o = w37Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((w37) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, w37Var);
                this.e.put(w37Var.b, w37Var);
                if (this.l) {
                    e(w37Var);
                    if (this.d.isEmpty()) {
                        this.h.add(w37Var);
                    } else {
                        v37 v37Var = (v37) this.g.get(w37Var);
                        if (v37Var != null) {
                            v37Var.a.d(v37Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final zye b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return zye.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            w37 w37Var = (w37) arrayList.get(i2);
            w37Var.d = i;
            i += w37Var.a.o.e.o();
        }
        return new bm8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            w37 w37Var = (w37) it.next();
            if (w37Var.c.isEmpty()) {
                v37 v37Var = (v37) this.g.get(w37Var);
                if (v37Var != null) {
                    v37Var.a.d(v37Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(w37 w37Var) {
        if (w37Var.e && w37Var.c.isEmpty()) {
            v37 v37Var = (v37) this.g.remove(w37Var);
            v37Var.getClass();
            u37 u37Var = v37Var.c;
            li0 li0Var = v37Var.a;
            li0Var.p(v37Var.b);
            li0Var.s(u37Var);
            li0Var.r(u37Var);
            this.h.remove(w37Var);
        }
    }

    public final void e(w37 w37Var) {
        sp6 sp6Var = w37Var.a;
        ?? r1 = new l37() {
            @Override
            public final void a(li0 li0Var, zye zyeVar) {
                zjb zjbVar = x37.this.f.h;
                zjbVar.i(2);
                zjbVar.j(22);
            }
        };
        u37 u37Var = new u37(this, w37Var);
        this.g.put(w37Var, new v37(sp6Var, r1, u37Var));
        Handler handler = new Handler(pjf.B(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = u37Var;
        ((CopyOnWriteArrayList) sp6Var.c.d).add(obj);
        Handler handler2 = new Handler(pjf.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = sp6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = u37Var;
        copyOnWriteArrayList.add(obj2);
        sp6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            w37 w37Var = (w37) arrayList.remove(i3);
            this.e.remove(w37Var.b);
            int i4 = -w37Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((w37) arrayList.get(i5)).d += i4;
            }
            w37Var.e = true;
            if (this.l) {
                d(w37Var);
            }
        }
    }
}
