package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class zc3 {
    public static final l40 h = new l40((byte) 2);
    public static final Random i = new Random();
    public cw6 d;
    public String f;
    public final wvb a = new wvb();
    public final uvb b = new uvb();
    public final HashMap c = new HashMap();
    public xvb e = xvb.a;
    public long g = -1;

    public final void a(yc3 yc3Var) {
        long j = yc3Var.c;
        if (j != -1 && yc3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(uj ujVar) {
        cw6 cw6Var;
        String str = this.f;
        if (str != null) {
            yc3 yc3Var = (yc3) this.c.get(str);
            yc3Var.getClass();
            a(yc3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            yc3 yc3Var2 = (yc3) it.next();
            it.remove();
            if (yc3Var2.e && (cw6Var = this.d) != null) {
                cw6Var.p(ujVar, yc3Var2.a);
            }
        }
    }

    public final defpackage.yc3 c(int r19, defpackage.a27 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc3.c(int, a27):yc3");
    }

    public final synchronized String d(xvb xvbVar, a27 a27Var) {
        return c(xvbVar.g(a27Var.a, this.b).c, a27Var).a;
    }

    public final void e(uj ujVar) {
        a27 a27Var;
        xvb xvbVar = ujVar.b;
        int i2 = ujVar.c;
        a27 a27Var2 = ujVar.d;
        boolean p = xvbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                yc3 yc3Var = (yc3) hashMap.get(str);
                yc3Var.getClass();
                a(yc3Var);
                return;
            }
            return;
        }
        yc3 yc3Var2 = (yc3) hashMap.get(str);
        this.f = c(i2, a27Var2).a;
        f(ujVar);
        if (a27Var2 != null) {
            long j = a27Var2.d;
            if (a27Var2.c()) {
                if (yc3Var2 == null || yc3Var2.c != j || (a27Var = yc3Var2.d) == null || a27Var.b != a27Var2.b || a27Var.c != a27Var2.c) {
                    c(i2, new a27(j, a27Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.uj r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc3.f(uj):void");
    }

    public final synchronized void g(uj ujVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            yc3 yc3Var = (yc3) it.next();
            if (yc3Var.a(ujVar)) {
                it.remove();
                boolean equals = yc3Var.a.equals(this.f);
                if (equals) {
                    a(yc3Var);
                }
                if (yc3Var.e) {
                    if (z && equals) {
                        boolean z2 = yc3Var.f;
                    }
                    this.d.p(ujVar, yc3Var.a);
                }
            }
        }
        e(ujVar);
    }
}
