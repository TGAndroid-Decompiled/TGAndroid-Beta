package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class xe3 {
    public static final t50 h = new t50((byte) 2);
    public static final Random i = new Random();
    public oz6 d;
    public String f;
    public final n0c a = new n0c();
    public final l0c b = new l0c();
    public final HashMap c = new HashMap();
    public o0c e = o0c.a;
    public long g = -1;

    public final void a(we3 we3Var) {
        long j = we3Var.c;
        if (j != -1 && we3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ok okVar) {
        oz6 oz6Var;
        String str = this.f;
        if (str != null) {
            we3 we3Var = (we3) this.c.get(str);
            we3Var.getClass();
            a(we3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            we3 we3Var2 = (we3) it.next();
            it.remove();
            if (we3Var2.e && (oz6Var = this.d) != null) {
                oz6Var.p(okVar, we3Var2.a);
            }
        }
    }

    public final defpackage.we3 c(int r19, defpackage.n57 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe3.c(int, n57):we3");
    }

    public final synchronized String d(o0c o0cVar, n57 n57Var) {
        return c(o0cVar.g(n57Var.a, this.b).c, n57Var).a;
    }

    public final void e(ok okVar) {
        n57 n57Var;
        o0c o0cVar = okVar.b;
        int i2 = okVar.c;
        n57 n57Var2 = okVar.d;
        boolean p = o0cVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                we3 we3Var = (we3) hashMap.get(str);
                we3Var.getClass();
                a(we3Var);
                return;
            }
            return;
        }
        we3 we3Var2 = (we3) hashMap.get(str);
        this.f = c(i2, n57Var2).a;
        f(okVar);
        if (n57Var2 != null) {
            long j = n57Var2.d;
            if (n57Var2.c()) {
                if (we3Var2 == null || we3Var2.c != j || (n57Var = we3Var2.d) == null || n57Var.b != n57Var2.b || n57Var.c != n57Var2.c) {
                    c(i2, new n57(j, n57Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.ok r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe3.f(ok):void");
    }

    public final synchronized void g(ok okVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            we3 we3Var = (we3) it.next();
            if (we3Var.a(okVar)) {
                it.remove();
                boolean equals = we3Var.a.equals(this.f);
                if (equals) {
                    a(we3Var);
                }
                if (we3Var.e) {
                    if (z && equals) {
                        boolean z2 = we3Var.f;
                    }
                    this.d.p(okVar, we3Var.a);
                }
            }
        }
        e(okVar);
    }
}
