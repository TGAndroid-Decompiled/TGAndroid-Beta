package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class yx6 {
    public final ec3 c;
    public final tmb d;
    public final jw3 e;
    public long f;
    public int g;
    public boolean h;
    public wx6 i;
    public final wx6[] j;
    public final wx6[] k;
    public wx6 l;
    public wx6 m;
    public int n;
    public Object o;
    public long p;
    public final txb a = new txb();
    public final vxb b = new vxb();
    public ArrayList q = new ArrayList();

    public yx6(ec3 ec3Var, tmb tmbVar, jw3 jw3Var, int i) {
        this.c = ec3Var;
        this.d = tmbVar;
        this.e = jw3Var;
        this.j = new wx6[i];
        this.k = new wx6[i];
    }

    public static boolean m(wx6[] wx6VarArr, long[] jArr, wx6 wx6Var, long j) {
        for (int i = 0; i < wx6VarArr.length; i++) {
            wx6 wx6Var2 = wx6VarArr[i];
            if (wx6Var2 != null) {
                wx6 wx6Var3 = wx6Var;
                while (true) {
                    wx6Var3 = wx6Var3.m;
                    if (wx6Var3 != null) {
                        if (wx6Var3 == wx6Var2) {
                            return true;
                        }
                    } else if (wx6Var2 == wx6Var) {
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

    public static t37 t(wxb wxbVar, Object obj, long j, long j2, vxb vxbVar, txb txbVar) {
        wxbVar.g(obj, txbVar);
        wxbVar.n(txbVar.c, vxbVar);
        wxbVar.b(obj);
        int i = ea.c.a;
        if (i != 0) {
            if (i == 1) {
                txbVar.f(0);
            }
            txbVar.g(0);
        }
        wxbVar.g(obj, txbVar);
        int c = txbVar.c(j);
        if (c == -1) {
            return new t37(obj, j2, txbVar.b(j));
        }
        return new t37(obj, c, txbVar.e(c), j2, -1);
    }

    public final wx6 a() {
        wx6 wx6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            wx6[] wx6VarArr = this.j;
            if (i2 >= wx6VarArr.length) {
                break;
            }
            if (this.i.equals(wx6VarArr[i2])) {
                wx6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            wx6[] wx6VarArr2 = this.k;
            int length = wx6VarArr2.length;
            wx6Var = this.i;
            if (i >= length) {
                break;
            }
            if (wx6Var.equals(wx6VarArr2[i])) {
                wx6VarArr2[i] = this.i.m;
            }
            i++;
        }
        wx6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            wx6 wx6Var2 = this.i;
            this.o = wx6Var2.b;
            this.p = wx6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        wx6 wx6Var = this.i;
        wx6Var.getClass();
        this.o = wx6Var.b;
        this.p = wx6Var.g.a.d;
        while (wx6Var != null) {
            wx6Var.i();
            wx6Var = wx6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final wx6 c() {
        wx6 wx6Var = this.i;
        while (wx6Var != null) {
            for (wx6 wx6Var2 : this.k) {
                if (wx6Var == wx6Var2) {
                    return wx6Var;
                }
            }
            wx6Var = wx6Var.m;
        }
        return wx6Var;
    }

    public final wx6 d() {
        wx6 wx6Var = this.i;
        while (wx6Var != null) {
            for (wx6 wx6Var2 : this.j) {
                if (wx6Var == wx6Var2) {
                    return wx6Var;
                }
            }
            wx6Var = wx6Var.m;
        }
        return wx6Var;
    }

    public final defpackage.xx6 e(defpackage.wxb r22, defpackage.wx6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx6.e(wxb, wx6, long):xx6");
    }

    public final wx6 f() {
        wx6[] wx6VarArr = this.j;
        if (wx6VarArr.length == 0) {
            return null;
        }
        wx6 wx6Var = wx6VarArr[0];
        for (wx6 wx6Var2 = this.i; wx6Var2 != null; wx6Var2 = wx6Var2.m) {
            int length = wx6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (wx6Var2 != wx6VarArr[i]) {
                    i++;
                } else {
                    wx6Var = wx6Var2;
                    break;
                }
            }
        }
        return wx6Var;
    }

    public final long g(wxb wxbVar, t37 t37Var) {
        Object obj = t37Var.a;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        if (t37Var.c()) {
            return txbVar.a(t37Var.b, t37Var.c);
        }
        int i = t37Var.e;
        if (i != -1) {
            txbVar.d(i);
            return 0L;
        }
        return txbVar.d;
    }

    public final xx6 h(wxb wxbVar, t37 t37Var, long j, long j2, long j3) {
        wxbVar.g(t37Var.a, this.a);
        boolean c = t37Var.c();
        Object obj = t37Var.a;
        if (c) {
            return i(wxbVar, obj, t37Var.b, t37Var.c, j, t37Var.d);
        }
        return j(wxbVar, obj, j2, j3, j, t37Var.d);
    }

    public final xx6 i(wxb wxbVar, Object obj, int i, int i2, long j, long j2) {
        t37 t37Var = new t37(obj, i, i2, j2, -1);
        txb txbVar = this.a;
        long a = wxbVar.g(obj, txbVar).a(i, i2);
        if (i2 == txbVar.e(i)) {
            ea eaVar = ea.c;
        }
        txbVar.g(i);
        long j3 = 0;
        if (a != -9223372036854775807L && 0 >= a) {
            j3 = Math.max(0L, a - 1);
        }
        return new xx6(t37Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final xx6 j(wxb wxbVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        int b = txbVar.b(j);
        if (b != -1) {
            txbVar.g(b);
            txbVar.g(b);
        }
        t37 t37Var = new t37(obj, j4, b);
        if (!t37Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(wxbVar, t37Var);
        boolean n = n(wxbVar, t37Var, z);
        long g = g(wxbVar, t37Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new xx6(t37Var, j5, j2, j3, g, false, z, o, n);
    }

    public final wx6 k(int i) {
        return this.k[i];
    }

    public final xx6 l(wxb wxbVar, xx6 xx6Var) {
        boolean z;
        t37 t37Var = xx6Var.a;
        int i = t37Var.e;
        if (!t37Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(wxbVar, t37Var);
        boolean n = n(wxbVar, t37Var, z2);
        long g = g(wxbVar, t37Var);
        Object obj = t37Var.a;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        if (t37Var.c()) {
            txbVar.g(t37Var.b);
        } else if (i != -1) {
            txbVar.g(i);
        }
        return new xx6(t37Var, xx6Var.b, xx6Var.c, xx6Var.d, g, false, z2, o, n);
    }

    public final boolean n(wxb wxbVar, t37 t37Var, boolean z) {
        int b = wxbVar.b(t37Var.a);
        txb txbVar = this.a;
        int i = wxbVar.f(b, txbVar, false).c;
        vxb vxbVar = this.b;
        if (wxbVar.m(i, vxbVar, 0L).h || wxbVar.d(b, txbVar, vxbVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(wxb wxbVar, t37 t37Var) {
        boolean z;
        if (!t37Var.c() && t37Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = t37Var.a;
        if (z) {
            if (wxbVar.m(wxbVar.g(obj, this.a).c, this.b, 0L).n == wxbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        wx6 wx6Var = this.m;
        if (wx6Var == null || wx6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                wx6 wx6Var2 = (wx6) this.q.get(i);
                if (!wx6Var2.h()) {
                    this.m = wx6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        t37 t37Var;
        wx6 wx6Var;
        hs5 p = ks5.p();
        for (wx6 wx6Var2 = this.i; wx6Var2 != null; wx6Var2 = wx6Var2.m) {
            p.c(wx6Var2.g.a);
        }
        wx6[] wx6VarArr = this.j;
        if (wx6VarArr.length != 0 && (wx6Var = wx6VarArr[0]) != null) {
            t37Var = wx6Var.g.a;
        } else {
            t37Var = null;
        }
        this.d.e(new kl6(this, p, t37Var, (byte) 8));
    }

    public final void r(long j) {
        boolean z;
        wx6 wx6Var = this.l;
        if (wx6Var != null) {
            if (wx6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            if (wx6Var.e) {
                wx6Var.a.u(j - wx6Var.p);
            }
        }
    }

    public final int s(wx6 wx6Var) {
        wx6[] wx6VarArr;
        wx6[] wx6VarArr2;
        wx6Var.getClass();
        if (wx6Var == this.l) {
            return 0;
        }
        this.l = wx6Var;
        int i = 0;
        while (true) {
            wx6Var = wx6Var.m;
            if (wx6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                wx6VarArr = this.j;
                int length = wx6VarArr.length;
                wx6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (wx6Var == wx6VarArr[i2]) {
                    wx6 wx6Var2 = this.i;
                    wx6VarArr[i2] = wx6Var2;
                    wx6VarArr2[i2] = wx6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < wx6VarArr2.length; i3++) {
                if (wx6Var == wx6VarArr2[i3]) {
                    wx6VarArr2[i3] = wx6VarArr[i3];
                    i |= 2;
                }
            }
            wx6Var.i();
            this.n--;
        }
        wx6 wx6Var3 = this.l;
        wx6Var3.getClass();
        if (wx6Var3.m != null) {
            wx6Var3.b();
            wx6Var3.m = null;
            wx6Var3.c();
        }
        q();
        return i;
    }

    public final t37 u(tk8 tk8Var, wxb wxbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        txb txbVar = this.a;
        int i = wxbVar.g(obj, txbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = wxbVar.b(obj2)) != -1 && wxbVar.f(b, txbVar, false).c == i) {
            v = this.p;
        } else {
            wx6 wx6Var = this.i;
            while (true) {
                if (wx6Var != null) {
                    if (wx6Var.b.equals(obj)) {
                        v = wx6Var.g.a.d;
                        break;
                    }
                    wx6Var = wx6Var.m;
                } else {
                    wx6 wx6Var2 = this.i;
                    while (true) {
                        if (wx6Var2 != null) {
                            int b2 = wxbVar.b(wx6Var2.b);
                            if (b2 != -1 && wxbVar.f(b2, txbVar, false).c == i) {
                                v = wx6Var2.g.a.d;
                                break;
                            }
                            wx6Var2 = wx6Var2.m;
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
        vxb vxbVar = this.b;
        if (!z && !z2) {
            t37 t37Var = tk8Var.b;
            long j2 = v;
            t37 t = t(wxbVar, obj, j, j2, vxbVar, txbVar);
            if (t37Var.c() && t37Var.equals(t)) {
                return t37Var;
            }
            wxbVar.g(obj, txbVar);
            return new t37(obj, j2, txbVar.b(j));
        }
        Object obj3 = obj;
        long j3 = v;
        wxbVar.g(obj3, txbVar);
        wxbVar.n(txbVar.c, vxbVar);
        int b3 = wxbVar.b(obj);
        boolean z4 = false;
        while (b3 >= vxbVar.m) {
            boolean z5 = true;
            wxbVar.f(b3, txbVar, true);
            if (ea.c.a <= 0) {
                z5 = z3;
            }
            z4 |= z5;
            vxb vxbVar2 = vxbVar;
            if (txbVar.c(txbVar.d) != -1) {
                obj3 = txbVar.b;
                obj3.getClass();
            }
            if (z4 && (!z5 || txbVar.d != 0)) {
                vxbVar = vxbVar2;
                break;
            }
            b3--;
            z3 = false;
            vxbVar = vxbVar2;
        }
        t37 t2 = t(wxbVar, obj3, j, j3, vxbVar, txbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            wxbVar.g(obj4, txbVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new t37(obj4, t2.d, txbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            wx6 wx6Var = (wx6) this.q.get(i);
            if (wx6Var.b.equals(obj)) {
                return wx6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(wxb wxbVar) {
        wxb wxbVar2;
        wx6 wx6Var;
        wx6 wx6Var2 = this.i;
        if (wx6Var2 == null) {
            return 0;
        }
        int b = wxbVar.b(wx6Var2.b);
        while (true) {
            wxbVar2 = wxbVar;
            b = wxbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                wx6Var = wx6Var2.m;
                if (wx6Var == null || wx6Var2.g.g) {
                    break;
                }
                wx6Var2 = wx6Var;
            }
            if (b == -1 || wx6Var == null || wxbVar2.b(wx6Var.b) != b) {
                break;
            }
            wx6Var2 = wx6Var;
            wxbVar = wxbVar2;
        }
        int s = s(wx6Var2);
        wx6Var2.g = l(wxbVar2, wx6Var2.g);
        return s;
    }

    public final int x(wxb wxbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        xx6 b;
        long j3;
        int i2;
        int i3;
        wx6 wx6Var = null;
        for (wx6 wx6Var2 = this.i; wx6Var2 != null; wx6Var2 = wx6Var2.m) {
            xx6 xx6Var = wx6Var2.g;
            t37 t37Var = xx6Var.a;
            if (wx6Var == null) {
                b = l(wxbVar, xx6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                xx6 e = e(wxbVar, wx6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = xx6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = xx6Var.b;
                    i = 0;
                    if (t37Var.equals(e.a)) {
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
                return s(wx6Var);
            }
            long j8 = xx6Var.d;
            long j9 = xx6Var.e;
            xx6 a = b.a(j8);
            wx6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + wx6Var2.p;
                }
                if (!a.f && m(this.j, jArr, wx6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, wx6Var2, j3);
                int s = s(wx6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || t37Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            wx6Var = wx6Var2;
        }
        return 0;
    }
}
