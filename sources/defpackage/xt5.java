package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
public final class xt5 implements mn6, qn6, rqa, of4, raa {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final ut5 J;
    public final ut5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public yl2 O;
    public wt5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public vt5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public cx4 Z;
    public final String a;
    public cx4 a0;
    public final byte b;
    public boolean b0;
    public final kc5 c;
    public w5e c0;
    public final vs5 d;
    public Set d0;
    public final t63 e;
    public int[] e0;
    public final cx4 f;
    public int f0;
    public boolean g0;
    public final fy3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final cy3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final yhg r;
    public xx3 r0;
    public final ta7 s;
    public xs5 s0;
    public final jr w;
    public final boolean x;
    public final rz y;

    public xt5(String str, int i, kc5 kc5Var, vs5 vs5Var, Map map, t63 t63Var, long j, cx4 cx4Var, fy3 fy3Var, cy3 cy3Var, yhg yhgVar, jr jrVar, int i2, br9 br9Var) {
        ta7 ta7Var;
        this.a = str;
        this.b = i;
        this.c = kc5Var;
        this.d = vs5Var;
        this.N = map;
        this.e = t63Var;
        this.f = cx4Var;
        this.h = fy3Var;
        this.n = cy3Var;
        this.r = yhgVar;
        this.w = jrVar;
        this.x = i2;
        if (br9Var != null) {
            ta7Var = new ta7(br9Var, (byte) 5);
        } else {
            ta7Var = new ta7("Loader:HlsSampleStreamWrapper");
        }
        this.s = ta7Var;
        rz rzVar = new rz();
        rzVar.c = null;
        rzVar.b = false;
        rzVar.d = null;
        this.y = rzVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new wt5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) {
            public final xt5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                xt5 xt5Var = this.b;
                switch (b) {
                    case 0:
                        xt5Var.B();
                        return;
                    default:
                        for (wt5 wt5Var : xt5Var.P) {
                            wt5Var.K(xt5Var.o0);
                        }
                        xt5Var.W = true;
                        xt5Var.B();
                        return;
                }
            }
        };
        this.K = new Runnable(this) {
            public final xt5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                xt5 xt5Var = this.b;
                switch (b) {
                    case 0:
                        xt5Var.B();
                        return;
                    default:
                        for (wt5 wt5Var : xt5Var.P) {
                            wt5Var.K(xt5Var.o0);
                        }
                        xt5Var.W = true;
                        xt5Var.B();
                        return;
                }
            }
        };
        this.L = ghe.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static fv3 n(int i, int i2) {
        rmf.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new fv3();
    }

    public static cx4 w(cx4 cx4Var, cx4 cx4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (cx4Var == null) {
            return cx4Var2;
        }
        String str = cx4Var.l;
        String str2 = cx4Var2.t;
        int h = vt7.h(str2);
        if (ghe.x(h, str) == 1) {
            b = ghe.y(h, str);
            str2 = vt7.d(b);
        } else {
            b = vt7.b(str, str2);
        }
        cx4Var2.o = cx4Var.o;
        cx4Var2.p = cx4Var.p;
        cx4Var2.q = cx4Var.q;
        cx4Var2.r = cx4Var.r;
        bx4 a = cx4Var2.a();
        a.a = cx4Var.a;
        a.b = cx4Var.b;
        a.c = t06.q(cx4Var.c);
        a.d = cx4Var.d;
        a.e = cx4Var.e;
        a.f = cx4Var.f;
        if (z) {
            i = cx4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = cx4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = cx4Var.q;
        a.o = cx4Var.p;
        a.n = cx4Var.o;
        a.p = cx4Var.r;
        if (h == 2) {
            a.z = cx4Var.A;
            a.A = cx4Var.B;
            a.a(cx4Var.F);
        }
        if (str2 != null) {
            a.s = vt7.n(str2);
        }
        int i3 = cx4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        mt7 mt7Var = cx4Var.m;
        if (mt7Var != null) {
            mt7 mt7Var2 = cx4Var2.m;
            if (mt7Var2 != null) {
                mt7Var = mt7Var2.b(mt7Var);
            }
            a.l = mt7Var;
        }
        return new cx4(a);
    }

    public static int z(int i) {
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 1;
        }
        return 0;
    }

    public final boolean A() {
        if (this.k0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void B() {
        boolean z;
        int i;
        cx4 w;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (wt5 wt5Var : this.P) {
                if (wt5Var.y() == null) {
                    return;
                }
            }
            w5e w5eVar = this.c0;
            if (w5eVar != null) {
                int i3 = w5eVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        wt5[] wt5VarArr = this.P;
                        if (i5 < wt5VarArr.length) {
                            cx4 y = wt5VarArr[i5].y();
                            y.getClass();
                            cx4 cx4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = cx4Var.t;
                            int h = vt7.h(str);
                            if (h != 3) {
                                if (h == vt7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == cx4Var.T) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    this.e0[i4] = i5;
                }
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((tt5) obj).c();
                }
                return;
            }
            int length = this.P.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                cx4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (vt7.m(str3)) {
                    i9 = 2;
                } else if (!vt7.i(str3)) {
                    if (vt7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            v5e v5eVar = this.d.i;
            int i10 = v5eVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            v5e[] v5eVarArr = new v5e[length];
            int i12 = 0;
            while (i12 < length) {
                cx4 y3 = this.P[i12].y();
                y3.getClass();
                cx4 cx4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    cx4[] cx4VarArr = new cx4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        cx4 cx4Var3 = v5eVar.d[i13];
                        if (i8 == 1 && cx4Var2 != null) {
                            cx4Var3 = cx4Var3.e(cx4Var2);
                        }
                        if (i10 == 1) {
                            w = y3.e(cx4Var3);
                        } else {
                            w = w(cx4Var3, y3, true);
                        }
                        cx4VarArr[i13] = w;
                    }
                    v5eVarArr[i12] = new v5e(str4, cx4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    cx4Var2 = (i8 == 2 && vt7.i(y3.t)) ? null : null;
                    StringBuilder l = w50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    bx4 a = w(cx4Var2, y3, false).a();
                    a.m = str4;
                    v5eVarArr[i12] = new v5e(sb, new cx4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = u(v5eVarArr);
            if (this.d0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            i4h.q(z);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.b1();
        }
    }

    public final void C() {
        this.s.b();
        vs5 vs5Var = this.d;
        ck0 ck0Var = vs5Var.o;
        if (ck0Var == null) {
            Uri uri = vs5Var.p;
            if (uri != null && uri.equals(vs5Var.q)) {
                vs5Var.g.i(vs5Var.p);
                return;
            }
            return;
        }
        throw ck0Var;
    }

    public final void D(v5e[] v5eVarArr, int... iArr) {
        this.c0 = u(v5eVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new lb5(this.c, (byte) 22));
        this.X = true;
    }

    public final void E() {
        for (wt5 wt5Var : this.P) {
            wt5Var.G(this.l0);
        }
        this.l0 = false;
    }

    @Override
    public final z5e E0(int i, int i2) {
        xs5 xs5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            i4h.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.Q[i3] = i;
                }
                r5 = this.Q[i3] == i ? this.P[i3] : n(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.P;
                if (i4 >= r1.length) {
                    break;
                } else if (this.Q[i4] == i) {
                    r5 = r1[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (r5 == 0) {
            if (this.p0) {
                return n(i, i2);
            }
            int length = this.P.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new wt5(this.e, this.h, this.n, this.N);
            r5.t = this.j0;
            if (z) {
                r5.L = this.r0;
                r5.C = true;
            }
            long j = this.q0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.s0 != null) {
                r5.F = xs5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            wt5[] wt5VarArr = this.P;
            String str = ghe.a;
            ?? copyOf2 = Arrays.copyOf(wt5VarArr, wt5VarArr.length + 1);
            copyOf2[wt5VarArr.length] = r5;
            this.P = (wt5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (z(i2) > z(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 == 5) {
            vt5 vt5Var = this.T;
            if (vt5Var == null) {
                vt5 vt5Var2 = new vt5(r5, this.x ? 1 : 0);
                this.T = vt5Var2;
                return vt5Var2;
            }
            return vt5Var;
        }
        return r5;
    }

    public final boolean F(long j, boolean z) {
        xs5 xs5Var;
        boolean z2;
        boolean J;
        this.j0 = j;
        if (A()) {
            this.k0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.H;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                xs5Var = (xs5) arrayList.get(i);
                if (xs5Var.h == j) {
                    break;
                }
            }
        }
        xs5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (int i2 = 0; i2 < length; i2++) {
                wt5 wt5Var = this.P[i2];
                if (xs5Var != null) {
                    J = wt5Var.I(xs5Var.f(i2));
                } else {
                    long h = h();
                    if (h != Long.MIN_VALUE && j >= h) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = wt5Var.J(j, z2);
                }
                if (J || (!this.i0[i2] && this.g0)) {
                }
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        ta7 ta7Var = this.s;
        if (ta7Var.b0()) {
            if (this.W) {
                for (wt5 wt5Var2 : this.P) {
                    wt5Var2.l();
                }
            }
            ta7Var.r();
            return true;
        }
        ta7Var.d = null;
        E();
        return true;
    }

    @Override
    public final void G(pn6 pn6Var, long j, long j2) {
        yl2 yl2Var = (yl2) pn6Var;
        this.O = null;
        if (yl2Var instanceof rs5) {
            rs5 rs5Var = (rs5) yl2Var;
            byte[] bArr = rs5Var.s;
            vs5 vs5Var = this.d;
            vs5Var.n = bArr;
            zo4 zo4Var = vs5Var.k;
            Uri uri = rs5Var.b.a;
            byte[] bArr2 = rs5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((t05) zo4Var.b).put(uri, bArr2);
        }
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.r.getClass();
        this.w.r(kn6Var, yl2Var.c, this.b, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n);
        if (!this.X) {
            xn6 xn6Var = new xn6();
            xn6Var.a = this.j0;
            s(new yn6(xn6Var));
            return;
        }
        this.c.b0(this);
    }

    public final void H(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt5.H(long):void");
    }

    @Override
    public final defpackage.nn6 N0(defpackage.pn6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt5.N0(pn6, long, long, java.io.IOException, int):nn6");
    }

    @Override
    public final void S() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        i4h.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override
    public final void d() {
        wt5[] wt5VarArr;
        for (wt5 wt5Var : this.P) {
            wt5Var.G(true);
            zx3 zx3Var = wt5Var.h;
            if (zx3Var != null) {
                zx3Var.c(wt5Var.e);
                wt5Var.h = null;
                wt5Var.g = null;
            }
        }
    }

    @Override
    public final boolean f() {
        return this.s.b0();
    }

    @Override
    public final long h() {
        if (A()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    public final boolean j(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt5.j(int):boolean");
    }

    @Override
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        yl2 yl2Var = (yl2) pn6Var;
        this.O = null;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.r.getClass();
        this.w.p(kn6Var, yl2Var.c, this.b, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n);
        if (!z) {
            if (A() || this.Y == 0) {
                E();
            }
            if (this.Y > 0) {
                this.c.b0(this);
            }
        }
    }

    @Override
    public final boolean s(defpackage.yn6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt5.s(yn6):boolean");
    }

    @Override
    public final long t() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.k0;
        }
        long j = this.j0;
        xs5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            if (arrayList.size() > 1) {
                y = (xs5) w50.g(2, arrayList);
            } else {
                y = null;
            }
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (wt5 wt5Var : this.P) {
                j = Math.max(j, wt5Var.s());
            }
        }
        return j;
    }

    public final w5e u(v5e[] v5eVarArr) {
        for (int i = 0; i < v5eVarArr.length; i++) {
            v5e v5eVar = v5eVarArr[i];
            cx4[] cx4VarArr = new cx4[v5eVar.a];
            for (int i2 = 0; i2 < v5eVar.a; i2++) {
                cx4 cx4Var = v5eVar.d[i2];
                int C0 = this.h.C0(cx4Var);
                bx4 a = cx4Var.a();
                a.W = C0;
                cx4VarArr[i2] = new cx4(a);
            }
            v5eVarArr[i] = new v5e(v5eVar.b, cx4VarArr);
        }
        return new w5e(v5eVarArr);
    }

    @Override
    public final void v(long j) {
        int size;
        ta7 ta7Var = this.s;
        if (!ta7Var.X() && !A()) {
            boolean b0 = ta7Var.b0();
            boolean z = false;
            vs5 vs5Var = this.d;
            ArrayList arrayList = this.H;
            List list = this.I;
            if (b0) {
                yl2 yl2Var = this.O;
                yl2Var.getClass();
                if (!(yl2Var instanceof xs5) || j(arrayList.size() - 1)) {
                    long j2 = this.o0;
                    if (j2 == Long.MIN_VALUE || yl2Var.h < j2) {
                        if (vs5Var.o == null) {
                            z = vs5Var.s.g(j, yl2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    ta7Var.r();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && vs5Var.c((xs5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                x(size2);
            }
            int size3 = arrayList.size();
            if (vs5Var.o == null && vs5Var.s.length() >= 2) {
                size = vs5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.o0 != Long.MIN_VALUE) {
                while (min > 0 && ((xs5) arrayList.get(min - 1)).h >= this.o0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                x(min);
            }
            if (z) {
                this.k0 = -9223372036854775807L;
                this.n0 = true;
            }
        }
    }

    @Override
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        yl2 yl2Var = (yl2) pn6Var;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        if (i != 0) {
            jlb jlbVar = yl2Var.r;
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
        }
        this.w.v(new kn6(jn6Var), yl2Var.c, this.b, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, i);
    }

    public final void x(int i) {
        ArrayList arrayList;
        i4h.q(!this.s.b0());
        while (true) {
            arrayList = this.H;
            if (i < arrayList.size()) {
                if (j(i)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        long j = y().n;
        xs5 xs5Var = (xs5) arrayList.get(i);
        ghe.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(xs5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, xs5Var.h);
        } else {
            ((xs5) hyg.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.C(xs5Var.h, this.U, j);
    }

    public final xs5 y() {
        return (xs5) w50.g(1, this.H);
    }

    @Override
    public final void F0(aha ahaVar) {
    }
}
