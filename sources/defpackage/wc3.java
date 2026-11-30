package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class wc3 {
    public static final l40 h = new l40((byte) 2);
    public static final Random i = new Random();
    public zu6 d;
    public String f;
    public final pub a = new pub();
    public final nub b = new nub();
    public final HashMap c = new HashMap();
    public qub e = qub.a;
    public long g = -1;

    public final void a(vc3 vc3Var) {
        long j = vc3Var.c;
        if (j != -1 && vc3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(tj tjVar) {
        zu6 zu6Var;
        String str = this.f;
        if (str != null) {
            vc3 vc3Var = (vc3) this.c.get(str);
            vc3Var.getClass();
            a(vc3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            vc3 vc3Var2 = (vc3) it.next();
            it.remove();
            if (vc3Var2.e && (zu6Var = this.d) != null) {
                zu6Var.p(tjVar, vc3Var2.a);
            }
        }
    }

    public final defpackage.vc3 c(int r19, defpackage.z07 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc3.c(int, z07):vc3");
    }

    public final synchronized String d(qub qubVar, z07 z07Var) {
        return c(qubVar.g(z07Var.a, this.b).c, z07Var).a;
    }

    public final void e(tj tjVar) {
        z07 z07Var;
        qub qubVar = tjVar.b;
        int i2 = tjVar.c;
        z07 z07Var2 = tjVar.d;
        boolean p = qubVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                vc3 vc3Var = (vc3) hashMap.get(str);
                vc3Var.getClass();
                a(vc3Var);
                return;
            }
            return;
        }
        vc3 vc3Var2 = (vc3) hashMap.get(str);
        this.f = c(i2, z07Var2).a;
        f(tjVar);
        if (z07Var2 != null) {
            long j = z07Var2.d;
            if (z07Var2.c()) {
                if (vc3Var2 == null || vc3Var2.c != j || (z07Var = vc3Var2.d) == null || z07Var.b != z07Var2.b || z07Var.c != z07Var2.c) {
                    c(i2, new z07(j, z07Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.tj r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc3.f(tj):void");
    }

    public final synchronized void g(tj tjVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            vc3 vc3Var = (vc3) it.next();
            if (vc3Var.a(tjVar)) {
                it.remove();
                boolean equals = vc3Var.a.equals(this.f);
                if (equals) {
                    a(vc3Var);
                }
                if (vc3Var.e) {
                    if (z && equals) {
                        boolean z2 = vc3Var.f;
                    }
                    this.d.p(tjVar, vc3Var.a);
                }
            }
        }
        e(tjVar);
    }
}
