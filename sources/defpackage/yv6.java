package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class yv6 {
    public final mb3 c;
    public final xjb d;
    public final ks3 e;
    public long f;
    public int g;
    public boolean h;
    public wv6 i;
    public final wv6[] j;
    public final wv6[] k;
    public wv6 l;
    public wv6 m;
    public int n;
    public Object o;
    public long p;
    public final zub a = new zub();
    public final bvb b = new bvb();
    public ArrayList q = new ArrayList();

    public yv6(mb3 mb3Var, xjb xjbVar, ks3 ks3Var, int i) {
        this.c = mb3Var;
        this.d = xjbVar;
        this.e = ks3Var;
        this.j = new wv6[i];
        this.k = new wv6[i];
    }

    public static boolean m(wv6[] wv6VarArr, long[] jArr, wv6 wv6Var, long j) {
        for (int i = 0; i < wv6VarArr.length; i++) {
            wv6 wv6Var2 = wv6VarArr[i];
            if (wv6Var2 != null) {
                wv6 wv6Var3 = wv6Var;
                while (true) {
                    wv6Var3 = wv6Var3.m;
                    if (wv6Var3 != null) {
                        if (wv6Var3 == wv6Var2) {
                            return true;
                        }
                    } else if (wv6Var2 == wv6Var) {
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

    public static s17 t(cvb cvbVar, Object obj, long j, long j2, bvb bvbVar, zub zubVar) {
        cvbVar.g(obj, zubVar);
        cvbVar.n(zubVar.c, bvbVar);
        cvbVar.b(obj);
        int i = ea.c.a;
        if (i != 0) {
            if (i == 1) {
                zubVar.f(0);
            }
            zubVar.g(0);
        }
        cvbVar.g(obj, zubVar);
        int c = zubVar.c(j);
        if (c == -1) {
            return new s17(obj, j2, zubVar.b(j));
        }
        return new s17(obj, c, zubVar.e(c), j2, -1);
    }

    public final wv6 a() {
        wv6 wv6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            wv6[] wv6VarArr = this.j;
            if (i2 >= wv6VarArr.length) {
                break;
            }
            if (this.i.equals(wv6VarArr[i2])) {
                wv6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            wv6[] wv6VarArr2 = this.k;
            int length = wv6VarArr2.length;
            wv6Var = this.i;
            if (i >= length) {
                break;
            }
            if (wv6Var.equals(wv6VarArr2[i])) {
                wv6VarArr2[i] = this.i.m;
            }
            i++;
        }
        wv6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            wv6 wv6Var2 = this.i;
            this.o = wv6Var2.b;
            this.p = wv6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        wv6 wv6Var = this.i;
        wv6Var.getClass();
        this.o = wv6Var.b;
        this.p = wv6Var.g.a.d;
        while (wv6Var != null) {
            wv6Var.i();
            wv6Var = wv6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final wv6 c() {
        wv6 wv6Var = this.i;
        while (wv6Var != null) {
            for (wv6 wv6Var2 : this.k) {
                if (wv6Var == wv6Var2) {
                    return wv6Var;
                }
            }
            wv6Var = wv6Var.m;
        }
        return wv6Var;
    }

    public final wv6 d() {
        wv6 wv6Var = this.i;
        while (wv6Var != null) {
            for (wv6 wv6Var2 : this.j) {
                if (wv6Var == wv6Var2) {
                    return wv6Var;
                }
            }
            wv6Var = wv6Var.m;
        }
        return wv6Var;
    }

    public final defpackage.xv6 e(defpackage.cvb r22, defpackage.wv6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv6.e(cvb, wv6, long):xv6");
    }

    public final wv6 f() {
        wv6[] wv6VarArr = this.j;
        if (wv6VarArr.length == 0) {
            return null;
        }
        wv6 wv6Var = wv6VarArr[0];
        for (wv6 wv6Var2 = this.i; wv6Var2 != null; wv6Var2 = wv6Var2.m) {
            int length = wv6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (wv6Var2 != wv6VarArr[i]) {
                    i++;
                } else {
                    wv6Var = wv6Var2;
                    break;
                }
            }
        }
        return wv6Var;
    }

    public final long g(cvb cvbVar, s17 s17Var) {
        Object obj = s17Var.a;
        zub zubVar = this.a;
        cvbVar.g(obj, zubVar);
        if (s17Var.c()) {
            return zubVar.a(s17Var.b, s17Var.c);
        }
        int i = s17Var.e;
        if (i != -1) {
            zubVar.d(i);
            return 0L;
        }
        return zubVar.d;
    }

    public final xv6 h(cvb cvbVar, s17 s17Var, long j, long j2, long j3) {
        cvbVar.g(s17Var.a, this.a);
        boolean c = s17Var.c();
        Object obj = s17Var.a;
        if (c) {
            return i(cvbVar, obj, s17Var.b, s17Var.c, j, s17Var.d);
        }
        return j(cvbVar, obj, j2, j3, j, s17Var.d);
    }

    public final xv6 i(cvb cvbVar, Object obj, int i, int i2, long j, long j2) {
        s17 s17Var = new s17(obj, i, i2, j2, -1);
        zub zubVar = this.a;
        long a = cvbVar.g(obj, zubVar).a(i, i2);
        if (i2 == zubVar.e(i)) {
            ea eaVar = ea.c;
        }
        zubVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new xv6(s17Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final xv6 j(cvb cvbVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        zub zubVar = this.a;
        cvbVar.g(obj, zubVar);
        int b = zubVar.b(j);
        if (b != -1) {
            zubVar.g(b);
            zubVar.g(b);
        }
        s17 s17Var = new s17(obj, j4, b);
        if (!s17Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(cvbVar, s17Var);
        boolean n = n(cvbVar, s17Var, z);
        long g = g(cvbVar, s17Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new xv6(s17Var, j5, j2, j3, g, false, z, o, n);
    }

    public final wv6 k(int i) {
        return this.k[i];
    }

    public final xv6 l(cvb cvbVar, xv6 xv6Var) {
        boolean z;
        s17 s17Var = xv6Var.a;
        int i = s17Var.e;
        if (!s17Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(cvbVar, s17Var);
        boolean n = n(cvbVar, s17Var, z2);
        long g = g(cvbVar, s17Var);
        Object obj = s17Var.a;
        zub zubVar = this.a;
        cvbVar.g(obj, zubVar);
        if (s17Var.c()) {
            zubVar.g(s17Var.b);
        } else if (i != -1) {
            zubVar.g(i);
        }
        return new xv6(s17Var, xv6Var.b, xv6Var.c, xv6Var.d, g, false, z2, o, n);
    }

    public final boolean n(cvb cvbVar, s17 s17Var, boolean z) {
        int b = cvbVar.b(s17Var.a);
        zub zubVar = this.a;
        int i = cvbVar.f(b, zubVar, false).c;
        bvb bvbVar = this.b;
        if (cvbVar.m(i, bvbVar, 0L).h || cvbVar.d(b, zubVar, bvbVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(cvb cvbVar, s17 s17Var) {
        boolean z;
        if (!s17Var.c() && s17Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = s17Var.a;
        if (z) {
            if (cvbVar.m(cvbVar.g(obj, this.a).c, this.b, 0L).n == cvbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        wv6 wv6Var = this.m;
        if (wv6Var == null || wv6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                wv6 wv6Var2 = (wv6) this.q.get(i);
                if (!wv6Var2.h()) {
                    this.m = wv6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        s17 s17Var;
        wv6 wv6Var;
        hq5 p = kq5.p();
        for (wv6 wv6Var2 = this.i; wv6Var2 != null; wv6Var2 = wv6Var2.m) {
            p.c(wv6Var2.g.a);
        }
        wv6[] wv6VarArr = this.j;
        if (wv6VarArr.length != 0 && (wv6Var = wv6VarArr[0]) != null) {
            s17Var = wv6Var.g.a;
        } else {
            s17Var = null;
        }
        this.d.e(new aj6(this, p, s17Var, (byte) 9));
    }

    public final void r(long j) {
        boolean z;
        wv6 wv6Var = this.l;
        if (wv6Var != null) {
            if (wv6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
            if (wv6Var.e) {
                wv6Var.a.u(j - wv6Var.p);
            }
        }
    }

    public final int s(wv6 wv6Var) {
        wv6[] wv6VarArr;
        wv6[] wv6VarArr2;
        wv6Var.getClass();
        if (wv6Var == this.l) {
            return 0;
        }
        this.l = wv6Var;
        int i = 0;
        while (true) {
            wv6Var = wv6Var.m;
            if (wv6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                wv6VarArr = this.j;
                int length = wv6VarArr.length;
                wv6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (wv6Var == wv6VarArr[i2]) {
                    wv6 wv6Var2 = this.i;
                    wv6VarArr[i2] = wv6Var2;
                    wv6VarArr2[i2] = wv6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < wv6VarArr2.length; i3++) {
                if (wv6Var == wv6VarArr2[i3]) {
                    wv6VarArr2[i3] = wv6VarArr[i3];
                    i |= 2;
                }
            }
            wv6Var.i();
            this.n--;
        }
        wv6 wv6Var3 = this.l;
        wv6Var3.getClass();
        if (wv6Var3.m != null) {
            wv6Var3.b();
            wv6Var3.m = null;
            wv6Var3.c();
        }
        q();
        return i;
    }

    public final s17 u(yh8 yh8Var, cvb cvbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        zub zubVar = this.a;
        int i = cvbVar.g(obj, zubVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = cvbVar.b(obj2)) != -1 && cvbVar.f(b, zubVar, false).c == i) {
            v = this.p;
        } else {
            wv6 wv6Var = this.i;
            while (true) {
                if (wv6Var != null) {
                    if (wv6Var.b.equals(obj)) {
                        v = wv6Var.g.a.d;
                        break;
                    }
                    wv6Var = wv6Var.m;
                } else {
                    wv6 wv6Var2 = this.i;
                    while (true) {
                        if (wv6Var2 != null) {
                            int b2 = cvbVar.b(wv6Var2.b);
                            if (b2 != -1 && cvbVar.f(b2, zubVar, false).c == i) {
                                v = wv6Var2.g.a.d;
                                break;
                            }
                            wv6Var2 = wv6Var2.m;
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
        bvb bvbVar = this.b;
        if (!z && !z2) {
            s17 s17Var = yh8Var.b;
            long j2 = v;
            s17 t = t(cvbVar, obj, j, j2, bvbVar, zubVar);
            if (s17Var.c() && s17Var.equals(t)) {
                return s17Var;
            }
            cvbVar.g(obj, zubVar);
            return new s17(obj, j2, zubVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        cvbVar.g(obj3, zubVar);
        cvbVar.n(zubVar.c, bvbVar);
        int b3 = cvbVar.b(obj);
        boolean z4 = false;
        while (b3 >= bvbVar.m) {
            boolean z5 = true;
            cvbVar.f(b3, zubVar, true);
            if (ea.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            bvb bvbVar2 = bvbVar;
            if (zubVar.c(zubVar.d) != -1) {
                obj3 = zubVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || zubVar.d != 0)) {
                bvbVar = bvbVar2;
                break;
            }
            b3--;
            z3 = false;
            bvbVar = bvbVar2;
        }
        s17 t2 = t(cvbVar, obj3, j, j3, bvbVar, zubVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            cvbVar.g(obj4, zubVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new s17(obj4, t2.d, zubVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            wv6 wv6Var = (wv6) this.q.get(i);
            if (wv6Var.b.equals(obj)) {
                return wv6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(cvb cvbVar) {
        cvb cvbVar2;
        wv6 wv6Var;
        wv6 wv6Var2 = this.i;
        if (wv6Var2 == null) {
            return 0;
        }
        int b = cvbVar.b(wv6Var2.b);
        while (true) {
            cvbVar2 = cvbVar;
            b = cvbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                wv6Var = wv6Var2.m;
                if (wv6Var == null || wv6Var2.g.g) {
                    break;
                }
                wv6Var2 = wv6Var;
            }
            if (b == -1 || wv6Var == null || cvbVar2.b(wv6Var.b) != b) {
                break;
            }
            wv6Var2 = wv6Var;
            cvbVar = cvbVar2;
        }
        int s = s(wv6Var2);
        wv6Var2.g = l(cvbVar2, wv6Var2.g);
        return s;
    }

    public final int x(cvb cvbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        xv6 b;
        long j3;
        int i2;
        int i3;
        wv6 wv6Var = null;
        for (wv6 wv6Var2 = this.i; wv6Var2 != null; wv6Var2 = wv6Var2.m) {
            xv6 xv6Var = wv6Var2.g;
            s17 s17Var = xv6Var.a;
            if (wv6Var == null) {
                b = l(cvbVar, xv6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                xv6 e = e(cvbVar, wv6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = xv6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = xv6Var.b;
                    i = 0;
                    if (s17Var.equals(e.a)) {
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
                return s(wv6Var);
            }
            long j8 = xv6Var.d;
            long j9 = xv6Var.e;
            xv6 a = b.a(j8);
            wv6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + wv6Var2.p;
                }
                if (!a.f && m(this.j, jArr, wv6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, wv6Var2, j3);
                int s = s(wv6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || s17Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            wv6Var = wv6Var2;
        }
        return 0;
    }
}
