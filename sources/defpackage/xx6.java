package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class xx6 {
    public final dc3 c;
    public final tmb d;
    public final iw3 e;
    public long f;
    public int g;
    public boolean h;
    public vx6 i;
    public final vx6[] j;
    public final vx6[] k;
    public vx6 l;
    public vx6 m;
    public int n;
    public Object o;
    public long p;
    public final uxb a = new uxb();
    public final wxb b = new wxb();
    public ArrayList q = new ArrayList();

    public xx6(dc3 dc3Var, tmb tmbVar, iw3 iw3Var, int i) {
        this.c = dc3Var;
        this.d = tmbVar;
        this.e = iw3Var;
        this.j = new vx6[i];
        this.k = new vx6[i];
    }

    public static boolean m(vx6[] vx6VarArr, long[] jArr, vx6 vx6Var, long j) {
        for (int i = 0; i < vx6VarArr.length; i++) {
            vx6 vx6Var2 = vx6VarArr[i];
            if (vx6Var2 != null) {
                vx6 vx6Var3 = vx6Var;
                while (true) {
                    vx6Var3 = vx6Var3.m;
                    if (vx6Var3 != null) {
                        if (vx6Var3 == vx6Var2) {
                            return true;
                        }
                    } else if (vx6Var2 == vx6Var) {
                        long j2 = jArr[i];
                        if (j2 == Long.MIN_VALUE || j2 >= j) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return false;
    }

    public static s37 t(xxb xxbVar, Object obj, long j, long j2, wxb wxbVar, uxb uxbVar) {
        xxbVar.g(obj, uxbVar);
        xxbVar.n(uxbVar.c, wxbVar);
        xxbVar.b(obj);
        int i = ea.c.a;
        if (i != 0) {
            if (i == 1) {
                uxbVar.f(0);
            }
            uxbVar.g(0);
        }
        xxbVar.g(obj, uxbVar);
        int c = uxbVar.c(j);
        if (c == -1) {
            return new s37(obj, j2, uxbVar.b(j));
        }
        return new s37(obj, c, uxbVar.e(c), j2, -1);
    }

    public final vx6 a() {
        vx6 vx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            vx6[] vx6VarArr = this.j;
            if (i2 >= vx6VarArr.length) {
                break;
            }
            if (this.i.equals(vx6VarArr[i2])) {
                vx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            vx6[] vx6VarArr2 = this.k;
            int length = vx6VarArr2.length;
            vx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (vx6Var.equals(vx6VarArr2[i])) {
                vx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        vx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            vx6 vx6Var2 = this.i;
            this.o = vx6Var2.b;
            this.p = vx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        vx6 vx6Var = this.i;
        vx6Var.getClass();
        this.o = vx6Var.b;
        this.p = vx6Var.g.a.d;
        while (vx6Var != null) {
            vx6Var.i();
            vx6Var = vx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final vx6 c() {
        vx6 vx6Var = this.i;
        while (vx6Var != null) {
            for (vx6 vx6Var2 : this.k) {
                if (vx6Var == vx6Var2) {
                    return vx6Var;
                }
            }
            vx6Var = vx6Var.m;
        }
        return vx6Var;
    }

    public final vx6 d() {
        vx6 vx6Var = this.i;
        while (vx6Var != null) {
            for (vx6 vx6Var2 : this.j) {
                if (vx6Var == vx6Var2) {
                    return vx6Var;
                }
            }
            vx6Var = vx6Var.m;
        }
        return vx6Var;
    }

    public final defpackage.wx6 e(defpackage.xxb r22, defpackage.vx6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx6.e(xxb, vx6, long):wx6");
    }

    public final vx6 f() {
        vx6[] vx6VarArr = this.j;
        if (vx6VarArr.length == 0) {
            return null;
        }
        vx6 vx6Var = vx6VarArr[0];
        for (vx6 vx6Var2 = this.i; vx6Var2 != null; vx6Var2 = vx6Var2.m) {
            int length = vx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (vx6Var2 != vx6VarArr[i]) {
                    i++;
                } else {
                    vx6Var = vx6Var2;
                    break;
                }
            }
        }
        return vx6Var;
    }

    public final long g(xxb xxbVar, s37 s37Var) {
        Object obj = s37Var.a;
        uxb uxbVar = this.a;
        xxbVar.g(obj, uxbVar);
        if (s37Var.c()) {
            return uxbVar.a(s37Var.b, s37Var.c);
        }
        int i = s37Var.e;
        if (i != -1) {
            uxbVar.d(i);
            return 0L;
        }
        return uxbVar.d;
    }

    public final wx6 h(xxb xxbVar, s37 s37Var, long j, long j2, long j3) {
        xxbVar.g(s37Var.a, this.a);
        boolean c = s37Var.c();
        Object obj = s37Var.a;
        if (c) {
            return i(xxbVar, obj, s37Var.b, s37Var.c, j, s37Var.d);
        }
        return j(xxbVar, obj, j2, j3, j, s37Var.d);
    }

    public final wx6 i(xxb xxbVar, Object obj, int i, int i2, long j, long j2) {
        s37 s37Var = new s37(obj, i, i2, j2, -1);
        uxb uxbVar = this.a;
        long a = xxbVar.g(obj, uxbVar).a(i, i2);
        if (i2 == uxbVar.e(i)) {
            ea eaVar = ea.c;
        }
        uxbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new wx6(s37Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final wx6 j(xxb xxbVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        uxb uxbVar = this.a;
        xxbVar.g(obj, uxbVar);
        int b = uxbVar.b(j);
        if (b != -1) {
            uxbVar.g(b);
            uxbVar.g(b);
        }
        s37 s37Var = new s37(obj, j4, b);
        if (!s37Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(xxbVar, s37Var);
        boolean n = n(xxbVar, s37Var, z);
        long g = g(xxbVar, s37Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new wx6(s37Var, j5, j2, j3, g, false, z, o, n);
    }

    public final vx6 k(int i) {
        return this.k[i];
    }

    public final wx6 l(xxb xxbVar, wx6 wx6Var) {
        boolean z;
        s37 s37Var = wx6Var.a;
        int i = s37Var.e;
        if (!s37Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(xxbVar, s37Var);
        boolean n = n(xxbVar, s37Var, z2);
        long g = g(xxbVar, s37Var);
        Object obj = s37Var.a;
        uxb uxbVar = this.a;
        xxbVar.g(obj, uxbVar);
        if (s37Var.c()) {
            uxbVar.g(s37Var.b);
        } else if (i != -1) {
            uxbVar.g(i);
        }
        return new wx6(s37Var, wx6Var.b, wx6Var.c, wx6Var.d, g, false, z2, o, n);
    }

    public final boolean n(xxb xxbVar, s37 s37Var, boolean z) {
        int b = xxbVar.b(s37Var.a);
        uxb uxbVar = this.a;
        int i = xxbVar.f(b, uxbVar, false).c;
        wxb wxbVar = this.b;
        if (xxbVar.m(i, wxbVar, 0L).h || xxbVar.d(b, uxbVar, wxbVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(xxb xxbVar, s37 s37Var) {
        boolean z;
        if (!s37Var.c() && s37Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = s37Var.a;
        if (z) {
            if (xxbVar.m(xxbVar.g(obj, this.a).c, this.b, 0L).n == xxbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        vx6 vx6Var = this.m;
        if (vx6Var == null || vx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                vx6 vx6Var2 = (vx6) this.q.get(i);
                if (!vx6Var2.h()) {
                    this.m = vx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        s37 s37Var;
        vx6 vx6Var;
        gs5 p = js5.p();
        for (vx6 vx6Var2 = this.i; vx6Var2 != null; vx6Var2 = vx6Var2.m) {
            p.c(vx6Var2.g.a);
        }
        vx6[] vx6VarArr = this.j;
        if (vx6VarArr.length != 0 && (vx6Var = vx6VarArr[0]) != null) {
            s37Var = vx6Var.g.a;
        } else {
            s37Var = null;
        }
        this.d.e(new jl6(this, p, s37Var, (byte) 8));
    }

    public final void r(long j) {
        boolean z;
        vx6 vx6Var = this.l;
        if (vx6Var != null) {
            if (vx6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
            if (vx6Var.e) {
                vx6Var.a.u(j - vx6Var.p);
            }
        }
    }

    public final int s(vx6 vx6Var) {
        vx6[] vx6VarArr;
        vx6[] vx6VarArr2;
        vx6Var.getClass();
        if (vx6Var == this.l) {
            return 0;
        }
        this.l = vx6Var;
        int i = 0;
        while (true) {
            vx6Var = vx6Var.m;
            if (vx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                vx6VarArr = this.j;
                int length = vx6VarArr.length;
                vx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (vx6Var == vx6VarArr[i2]) {
                    vx6 vx6Var2 = this.i;
                    vx6VarArr[i2] = vx6Var2;
                    vx6VarArr2[i2] = vx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < vx6VarArr2.length; i3++) {
                if (vx6Var == vx6VarArr2[i3]) {
                    vx6VarArr2[i3] = vx6VarArr[i3];
                    i |= 2;
                }
            }
            vx6Var.i();
            this.n--;
        }
        vx6 vx6Var3 = this.l;
        vx6Var3.getClass();
        if (vx6Var3.m != null) {
            vx6Var3.b();
            vx6Var3.m = null;
            vx6Var3.c();
        }
        q();
        return i;
    }

    public final s37 u(tk8 tk8Var, xxb xxbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        uxb uxbVar = this.a;
        int i = xxbVar.g(obj, uxbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = xxbVar.b(obj2)) != -1 && xxbVar.f(b, uxbVar, false).c == i) {
            v = this.p;
        } else {
            vx6 vx6Var = this.i;
            while (true) {
                if (vx6Var != null) {
                    if (vx6Var.b.equals(obj)) {
                        v = vx6Var.g.a.d;
                        break;
                    }
                    vx6Var = vx6Var.m;
                } else {
                    vx6 vx6Var2 = this.i;
                    while (true) {
                        if (vx6Var2 != null) {
                            int b2 = xxbVar.b(vx6Var2.b);
                            if (b2 != -1 && xxbVar.f(b2, uxbVar, false).c == i) {
                                v = vx6Var2.g.a.d;
                                break;
                            }
                            vx6Var2 = vx6Var2.m;
                        } else {
                            v = v(obj);
                            if (v == -1) {
                                v = this.f;
                                this.f = 1 + v;
                                if (this.i == null) {
                                    this.o = obj;
                                    this.p = v;
                                }
                            }
                        }
                    }
                }
            }
        }
        wxb wxbVar = this.b;
        if (!z && !z2) {
            s37 s37Var = tk8Var.b;
            long j2 = v;
            s37 t = t(xxbVar, obj, j, j2, wxbVar, uxbVar);
            if (s37Var.c() && s37Var.equals(t)) {
                return s37Var;
            }
            xxbVar.g(obj, uxbVar);
            return new s37(obj, j2, uxbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        xxbVar.g(obj3, uxbVar);
        xxbVar.n(uxbVar.c, wxbVar);
        int b3 = xxbVar.b(obj);
        boolean z4 = false;
        while (b3 >= wxbVar.m) {
            boolean z5 = true;
            xxbVar.f(b3, uxbVar, true);
            if (ea.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            wxb wxbVar2 = wxbVar;
            if (uxbVar.c(uxbVar.d) != -1) {
                obj3 = uxbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || uxbVar.d != 0)) {
                wxbVar = wxbVar2;
                break;
            }
            b3--;
            z3 = false;
            wxbVar = wxbVar2;
        }
        s37 t2 = t(xxbVar, obj3, j, j3, wxbVar, uxbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            xxbVar.g(obj4, uxbVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new s37(obj4, t2.d, uxbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            vx6 vx6Var = (vx6) this.q.get(i);
            if (vx6Var.b.equals(obj)) {
                return vx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(xxb xxbVar) {
        xxb xxbVar2;
        vx6 vx6Var;
        vx6 vx6Var2 = this.i;
        if (vx6Var2 == null) {
            return 0;
        }
        int b = xxbVar.b(vx6Var2.b);
        while (true) {
            xxbVar2 = xxbVar;
            b = xxbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                vx6Var = vx6Var2.m;
                if (vx6Var == null || vx6Var2.g.g) {
                    break;
                }
                vx6Var2 = vx6Var;
            }
            if (b == -1 || vx6Var == null || xxbVar2.b(vx6Var.b) != b) {
                break;
            }
            vx6Var2 = vx6Var;
            xxbVar = xxbVar2;
        }
        int s = s(vx6Var2);
        vx6Var2.g = l(xxbVar2, vx6Var2.g);
        return s;
    }

    public final int x(xxb xxbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        wx6 b;
        long j3;
        int i2;
        int i3;
        vx6 vx6Var = null;
        for (vx6 vx6Var2 = this.i; vx6Var2 != null; vx6Var2 = vx6Var2.m) {
            wx6 wx6Var = vx6Var2.g;
            s37 s37Var = wx6Var.a;
            if (vx6Var == null) {
                b = l(xxbVar, wx6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                wx6 e = e(xxbVar, vx6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = wx6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = wx6Var.b;
                    i = 0;
                    if (s37Var.equals(e.a)) {
                        if (j6 == j4) {
                            b = e;
                        } else if (j5 != -9223372036854775807L) {
                            long j7 = e.c;
                            if (j7 != -9223372036854775807L) {
                                if (Math.abs((j4 - j7) - (j6 - j5)) < 5000000) {
                                    b = e.b(j6, j5);
                                }
                            }
                        }
                    }
                }
                return s(vx6Var);
            }
            long j8 = wx6Var.d;
            long j9 = wx6Var.e;
            wx6 a = b.a(j8);
            vx6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + vx6Var2.p;
                }
                if (!a.f && m(this.j, jArr, vx6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, vx6Var2, j3);
                int s = s(vx6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || s37Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            vx6Var = vx6Var2;
        }
        return 0;
    }
}
