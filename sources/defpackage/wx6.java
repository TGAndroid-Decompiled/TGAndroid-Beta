package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class wx6 {
    public final dc3 c;
    public final smb d;
    public final iw3 e;
    public long f;
    public int g;
    public boolean h;
    public ux6 i;
    public final ux6[] j;
    public final ux6[] k;
    public ux6 l;
    public ux6 m;
    public int n;
    public Object o;
    public long p;
    public final txb a = new txb();
    public final vxb b = new vxb();
    public ArrayList q = new ArrayList();

    public wx6(dc3 dc3Var, smb smbVar, iw3 iw3Var, int i) {
        this.c = dc3Var;
        this.d = smbVar;
        this.e = iw3Var;
        this.j = new ux6[i];
        this.k = new ux6[i];
    }

    public static boolean m(ux6[] ux6VarArr, long[] jArr, ux6 ux6Var, long j) {
        for (int i = 0; i < ux6VarArr.length; i++) {
            ux6 ux6Var2 = ux6VarArr[i];
            if (ux6Var2 != null) {
                ux6 ux6Var3 = ux6Var;
                while (true) {
                    ux6Var3 = ux6Var3.m;
                    if (ux6Var3 != null) {
                        if (ux6Var3 == ux6Var2) {
                            return true;
                        }
                    } else if (ux6Var2 == ux6Var) {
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

    public static r37 t(wxb wxbVar, Object obj, long j, long j2, vxb vxbVar, txb txbVar) {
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
            return new r37(obj, j2, txbVar.b(j));
        }
        return new r37(obj, c, txbVar.e(c), j2, -1);
    }

    public final ux6 a() {
        ux6 ux6Var;
        if (this.i == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            ux6[] ux6VarArr = this.j;
            if (i2 >= ux6VarArr.length) {
                break;
            }
            if (this.i.equals(ux6VarArr[i2])) {
                ux6VarArr[i2] = this.i.m;
            }
            i2++;
        }
        this.i.getClass();
        while (true) {
            ux6[] ux6VarArr2 = this.k;
            int length = ux6VarArr2.length;
            ux6Var = this.i;
            if (i >= length) {
                break;
            }
            if (ux6Var.equals(ux6VarArr2[i])) {
                ux6VarArr2[i] = this.i.m;
            }
            i++;
        }
        ux6Var.getClass();
        this.i.i();
        int i3 = this.n - 1;
        this.n = i3;
        if (i3 == 0) {
            this.l = null;
            ux6 ux6Var2 = this.i;
            this.o = ux6Var2.b;
            this.p = ux6Var2.g.a.d;
        }
        this.i = this.i.m;
        q();
        return this.i;
    }

    public final void b() {
        if (this.n == 0) {
            return;
        }
        ux6 ux6Var = this.i;
        ux6Var.getClass();
        this.o = ux6Var.b;
        this.p = ux6Var.g.a.d;
        while (ux6Var != null) {
            ux6Var.i();
            ux6Var = ux6Var.m;
        }
        this.i = null;
        this.l = null;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
        this.n = 0;
        q();
    }

    public final ux6 c() {
        ux6 ux6Var = this.i;
        while (ux6Var != null) {
            for (ux6 ux6Var2 : this.k) {
                if (ux6Var == ux6Var2) {
                    return ux6Var;
                }
            }
            ux6Var = ux6Var.m;
        }
        return ux6Var;
    }

    public final ux6 d() {
        ux6 ux6Var = this.i;
        while (ux6Var != null) {
            for (ux6 ux6Var2 : this.j) {
                if (ux6Var == ux6Var2) {
                    return ux6Var;
                }
            }
            ux6Var = ux6Var.m;
        }
        return ux6Var;
    }

    public final defpackage.vx6 e(defpackage.wxb r22, defpackage.ux6 r23, long r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx6.e(wxb, ux6, long):vx6");
    }

    public final ux6 f() {
        ux6[] ux6VarArr = this.j;
        if (ux6VarArr.length == 0) {
            return null;
        }
        ux6 ux6Var = ux6VarArr[0];
        for (ux6 ux6Var2 = this.i; ux6Var2 != null; ux6Var2 = ux6Var2.m) {
            int length = ux6VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (ux6Var2 != ux6VarArr[i]) {
                    i++;
                } else {
                    ux6Var = ux6Var2;
                    break;
                }
            }
        }
        return ux6Var;
    }

    public final long g(wxb wxbVar, r37 r37Var) {
        Object obj = r37Var.a;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        if (r37Var.c()) {
            return txbVar.a(r37Var.b, r37Var.c);
        }
        int i = r37Var.e;
        if (i != -1) {
            txbVar.d(i);
            return 0L;
        }
        return txbVar.d;
    }

    public final vx6 h(wxb wxbVar, r37 r37Var, long j, long j2, long j3) {
        wxbVar.g(r37Var.a, this.a);
        boolean c = r37Var.c();
        Object obj = r37Var.a;
        if (c) {
            return i(wxbVar, obj, r37Var.b, r37Var.c, j, r37Var.d);
        }
        return j(wxbVar, obj, j2, j3, j, r37Var.d);
    }

    public final vx6 i(wxb wxbVar, Object obj, int i, int i2, long j, long j2) {
        r37 r37Var = new r37(obj, i, i2, j2, -1);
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
        return new vx6(r37Var, j3, -9223372036854775807L, j, a, false, false, false, false);
    }

    public final vx6 j(wxb wxbVar, Object obj, long j, long j2, long j3, long j4) {
        boolean z;
        long j5;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        int b = txbVar.b(j);
        if (b != -1) {
            txbVar.g(b);
            txbVar.g(b);
        }
        r37 r37Var = new r37(obj, j4, b);
        if (!r37Var.c() && b == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean o = o(wxbVar, r37Var);
        boolean n = n(wxbVar, r37Var, z);
        long g = g(wxbVar, r37Var);
        if (g != -9223372036854775807L && j >= g) {
            j5 = Math.max(0L, g - 1);
        } else {
            j5 = j;
        }
        return new vx6(r37Var, j5, j2, j3, g, false, z, o, n);
    }

    public final ux6 k(int i) {
        return this.k[i];
    }

    public final vx6 l(wxb wxbVar, vx6 vx6Var) {
        boolean z;
        r37 r37Var = vx6Var.a;
        int i = r37Var.e;
        if (!r37Var.c() && i == -1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        boolean o = o(wxbVar, r37Var);
        boolean n = n(wxbVar, r37Var, z2);
        long g = g(wxbVar, r37Var);
        Object obj = r37Var.a;
        txb txbVar = this.a;
        wxbVar.g(obj, txbVar);
        if (r37Var.c()) {
            txbVar.g(r37Var.b);
        } else if (i != -1) {
            txbVar.g(i);
        }
        return new vx6(r37Var, vx6Var.b, vx6Var.c, vx6Var.d, g, false, z2, o, n);
    }

    public final boolean n(wxb wxbVar, r37 r37Var, boolean z) {
        int b = wxbVar.b(r37Var.a);
        txb txbVar = this.a;
        int i = wxbVar.f(b, txbVar, false).c;
        vxb vxbVar = this.b;
        if (wxbVar.m(i, vxbVar, 0L).h || wxbVar.d(b, txbVar, vxbVar, this.g, this.h) != -1 || !z) {
            return false;
        }
        return true;
    }

    public final boolean o(wxb wxbVar, r37 r37Var) {
        boolean z;
        if (!r37Var.c() && r37Var.e == -1) {
            z = true;
        } else {
            z = false;
        }
        Object obj = r37Var.a;
        if (z) {
            if (wxbVar.m(wxbVar.g(obj, this.a).c, this.b, 0L).n == wxbVar.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void p() {
        ux6 ux6Var = this.m;
        if (ux6Var == null || ux6Var.h()) {
            this.m = null;
            for (int i = 0; i < this.q.size(); i++) {
                ux6 ux6Var2 = (ux6) this.q.get(i);
                if (!ux6Var2.h()) {
                    this.m = ux6Var2;
                    return;
                }
            }
        }
    }

    public final void q() {
        r37 r37Var;
        ux6 ux6Var;
        fs5 p = is5.p();
        for (ux6 ux6Var2 = this.i; ux6Var2 != null; ux6Var2 = ux6Var2.m) {
            p.c(ux6Var2.g.a);
        }
        ux6[] ux6VarArr = this.j;
        if (ux6VarArr.length != 0 && (ux6Var = ux6VarArr[0]) != null) {
            r37Var = ux6Var.g.a;
        } else {
            r37Var = null;
        }
        this.d.e(new il6(this, p, r37Var, (byte) 8));
    }

    public final void r(long j) {
        boolean z;
        ux6 ux6Var = this.l;
        if (ux6Var != null) {
            if (ux6Var.m == null) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            if (ux6Var.e) {
                ux6Var.a.u(j - ux6Var.p);
            }
        }
    }

    public final int s(ux6 ux6Var) {
        ux6[] ux6VarArr;
        ux6[] ux6VarArr2;
        ux6Var.getClass();
        if (ux6Var == this.l) {
            return 0;
        }
        this.l = ux6Var;
        int i = 0;
        while (true) {
            ux6Var = ux6Var.m;
            if (ux6Var == null) {
                break;
            }
            int i2 = 0;
            while (true) {
                ux6VarArr = this.j;
                int length = ux6VarArr.length;
                ux6VarArr2 = this.k;
                if (i2 >= length) {
                    break;
                }
                if (ux6Var == ux6VarArr[i2]) {
                    ux6 ux6Var2 = this.i;
                    ux6VarArr[i2] = ux6Var2;
                    ux6VarArr2[i2] = ux6Var2;
                    i = 3;
                }
                i2++;
            }
            for (int i3 = 0; i3 < ux6VarArr2.length; i3++) {
                if (ux6Var == ux6VarArr2[i3]) {
                    ux6VarArr2[i3] = ux6VarArr[i3];
                    i |= 2;
                }
            }
            ux6Var.i();
            this.n--;
        }
        ux6 ux6Var3 = this.l;
        ux6Var3.getClass();
        if (ux6Var3.m != null) {
            ux6Var3.b();
            ux6Var3.m = null;
            ux6Var3.c();
        }
        q();
        return i;
    }

    public final r37 u(sk8 sk8Var, wxb wxbVar, Object obj, long j, boolean z, boolean z2) {
        long v;
        int b;
        txb txbVar = this.a;
        int i = wxbVar.g(obj, txbVar).c;
        Object obj2 = this.o;
        boolean z3 = false;
        if (obj2 != null && (b = wxbVar.b(obj2)) != -1 && wxbVar.f(b, txbVar, false).c == i) {
            v = this.p;
        } else {
            ux6 ux6Var = this.i;
            while (true) {
                if (ux6Var != null) {
                    if (ux6Var.b.equals(obj)) {
                        v = ux6Var.g.a.d;
                        break;
                    }
                    ux6Var = ux6Var.m;
                } else {
                    ux6 ux6Var2 = this.i;
                    while (true) {
                        if (ux6Var2 != null) {
                            int b2 = wxbVar.b(ux6Var2.b);
                            if (b2 != -1 && wxbVar.f(b2, txbVar, false).c == i) {
                                v = ux6Var2.g.a.d;
                                break;
                            }
                            ux6Var2 = ux6Var2.m;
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
            r37 r37Var = sk8Var.b;
            long j2 = v;
            r37 t = t(wxbVar, obj, j, j2, vxbVar, txbVar);
            if (r37Var.c() && r37Var.equals(t)) {
                return r37Var;
            }
            wxbVar.g(obj, txbVar);
            return new r37(obj, j2, txbVar.b(j));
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
        r37 t2 = t(wxbVar, obj3, j, j3, vxbVar, txbVar);
        Object obj4 = t2.a;
        int i2 = t2.b;
        if (i2 != -1 && !z) {
            wxbVar.g(obj4, txbVar);
            ea.c.a(i2).getClass();
            if (0 != j) {
                return new r37(obj4, t2.d, txbVar.b(j));
            }
        }
        return t2;
    }

    public final long v(Object obj) {
        for (int i = 0; i < this.q.size(); i++) {
            ux6 ux6Var = (ux6) this.q.get(i);
            if (ux6Var.b.equals(obj)) {
                return ux6Var.g.a.d;
            }
        }
        return -1L;
    }

    public final int w(wxb wxbVar) {
        wxb wxbVar2;
        ux6 ux6Var;
        ux6 ux6Var2 = this.i;
        if (ux6Var2 == null) {
            return 0;
        }
        int b = wxbVar.b(ux6Var2.b);
        while (true) {
            wxbVar2 = wxbVar;
            b = wxbVar2.d(b, this.a, this.b, this.g, this.h);
            while (true) {
                ux6Var = ux6Var2.m;
                if (ux6Var == null || ux6Var2.g.g) {
                    break;
                }
                ux6Var2 = ux6Var;
            }
            if (b == -1 || ux6Var == null || wxbVar2.b(ux6Var.b) != b) {
                break;
            }
            ux6Var2 = ux6Var;
            wxbVar = wxbVar2;
        }
        int s = s(ux6Var2);
        ux6Var2.g = l(wxbVar2, ux6Var2.g);
        return s;
    }

    public final int x(wxb wxbVar, long j, long[] jArr, long[] jArr2) {
        long j2;
        int i;
        vx6 b;
        long j3;
        int i2;
        int i3;
        ux6 ux6Var = null;
        for (ux6 ux6Var2 = this.i; ux6Var2 != null; ux6Var2 = ux6Var2.m) {
            vx6 vx6Var = ux6Var2.g;
            r37 r37Var = vx6Var.a;
            if (ux6Var == null) {
                b = l(wxbVar, vx6Var);
                j2 = -9223372036854775807L;
                i = 0;
            } else {
                vx6 e = e(wxbVar, ux6Var, j);
                if (e != null) {
                    long j4 = e.b;
                    long j5 = vx6Var.c;
                    j2 = -9223372036854775807L;
                    long j6 = vx6Var.b;
                    i = 0;
                    if (r37Var.equals(e.a)) {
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
                return s(ux6Var);
            }
            long j8 = vx6Var.d;
            long j9 = vx6Var.e;
            vx6 a = b.a(j8);
            ux6Var2.g = a;
            long j10 = b.e;
            if (j9 != j10) {
                if (j10 == j2) {
                    j3 = Long.MAX_VALUE;
                } else {
                    j3 = j10 + ux6Var2.p;
                }
                if (!a.f && m(this.j, jArr, ux6Var2, j3)) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                boolean m = m(this.k, jArr2, ux6Var2, j3);
                int s = s(ux6Var2);
                if (s != 0) {
                    return s;
                }
                if (i2 != 0 && (j9 != j2 || r37Var.e != -1)) {
                    i3 = 1;
                } else {
                    i3 = i;
                }
                if (m) {
                    return i3 | 2;
                }
                return i3;
            }
            ux6Var = ux6Var2;
        }
        return 0;
    }
}
