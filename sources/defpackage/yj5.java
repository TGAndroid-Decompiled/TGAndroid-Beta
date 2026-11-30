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
public final class yj5 implements tc6, xc6, bca, r84, ow9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final vj5 G;
    public final vj5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public ai2 L;
    public xj5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public wj5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public np4 W;
    public np4 X;
    public boolean Y;
    public s5c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final bj4 c;
    public int c0;
    public final wi5 d;
    public boolean d0;
    public final wz6 e;
    public boolean[] e0;
    public final np4 f;
    public boolean[] f0;
    public long g0;
    public final cs3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final zr3 n;
    public long n0;
    public ur3 o0;
    public yi5 p0;
    public final obf r;
    public final wz6 s;
    public final kp w;
    public final boolean x;
    public final qx y;

    public yj5(String str, int i, bj4 bj4Var, wi5 wi5Var, Map map, wz6 wz6Var, long j, np4 np4Var, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, int i2, gd9 gd9Var) {
        wz6 wz6Var2;
        this.a = str;
        this.b = i;
        this.c = bj4Var;
        this.d = wi5Var;
        this.K = map;
        this.e = wz6Var;
        this.f = np4Var;
        this.h = cs3Var;
        this.n = zr3Var;
        this.r = obfVar;
        this.w = kpVar;
        this.x = i2;
        if (gd9Var != null) {
            wz6Var2 = new wz6(gd9Var, (byte) 5);
        } else {
            wz6Var2 = new wz6("Loader:HlsSampleStreamWrapper");
        }
        this.s = wz6Var2;
        qx qxVar = new qx();
        qxVar.c = null;
        qxVar.b = false;
        qxVar.d = null;
        this.y = qxVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new xj5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final yj5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                yj5 yj5Var = this.b;
                switch (b) {
                    case 0:
                        yj5Var.A();
                        return;
                    default:
                        for (xj5 xj5Var : yj5Var.M) {
                            xj5Var.K(yj5Var.l0);
                        }
                        yj5Var.T = true;
                        yj5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final yj5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                yj5 yj5Var = this.b;
                switch (b) {
                    case 0:
                        yj5Var.A();
                        return;
                    default:
                        for (xj5 xj5Var : yj5Var.M) {
                            xj5Var.K(yj5Var.l0);
                        }
                        yj5Var.T = true;
                        yj5Var.A();
                        return;
                }
            }
        };
        this.I = egc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static cp3 j(int i, int i2) {
        xjd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new cp3();
    }

    public static np4 u(np4 np4Var, np4 np4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (np4Var == null) {
            return np4Var2;
        }
        String str = np4Var.l;
        String str2 = np4Var2.t;
        int h = oi7.h(str2);
        if (egc.v(h, str) == 1) {
            b = egc.w(h, str);
            str2 = oi7.d(b);
        } else {
            b = oi7.b(str, str2);
        }
        np4Var2.o = np4Var.o;
        np4Var2.p = np4Var.p;
        np4Var2.q = np4Var.q;
        np4Var2.r = np4Var.r;
        mp4 a = np4Var2.a();
        a.a = np4Var.a;
        a.b = np4Var.b;
        a.c = sq5.q(np4Var.c);
        a.d = np4Var.d;
        a.e = np4Var.e;
        a.f = np4Var.f;
        if (z) {
            i = np4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = np4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = np4Var.q;
        a.o = np4Var.p;
        a.n = np4Var.o;
        a.p = np4Var.r;
        if (h == 2) {
            a.z = np4Var.A;
            a.A = np4Var.B;
            a.a(np4Var.F);
        }
        if (str2 != null) {
            a.s = oi7.n(str2);
        }
        int i3 = np4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        fi7 fi7Var = np4Var.m;
        if (fi7Var != null) {
            fi7 fi7Var2 = np4Var2.m;
            if (fi7Var2 != null) {
                fi7Var = fi7Var2.b(fi7Var);
            }
            a.l = fi7Var;
        }
        return new np4(a);
    }

    public static int y(int i) {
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

    public final void A() {
        boolean z;
        int i;
        np4 u;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (xj5 xj5Var : this.M) {
                if (xj5Var.y() == null) {
                    return;
                }
            }
            s5c s5cVar = this.Z;
            if (s5cVar != null) {
                int i3 = s5cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        xj5[] xj5VarArr = this.M;
                        if (i5 < xj5VarArr.length) {
                            np4 y = xj5VarArr[i5].y();
                            y.getClass();
                            np4 np4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = np4Var.t;
                            int h = oi7.h(str);
                            if (h != 3) {
                                if (h == oi7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == np4Var.T) {
                                    break;
                                }
                                i5++;
                            }
                        }
                    }
                    this.b0[i4] = i5;
                }
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((uj5) obj).b();
                }
                return;
            }
            int length = this.M.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                np4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (oi7.m(str3)) {
                    i9 = 2;
                } else if (!oi7.i(str3)) {
                    if (oi7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            r5c r5cVar = this.d.i;
            int i10 = r5cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            r5c[] r5cVarArr = new r5c[length];
            int i12 = 0;
            while (i12 < length) {
                np4 y3 = this.M[i12].y();
                y3.getClass();
                np4 np4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    np4[] np4VarArr = new np4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        np4 np4Var3 = r5cVar.d[i13];
                        if (i8 == 1 && np4Var2 != null) {
                            np4Var3 = np4Var3.d(np4Var2);
                        }
                        if (i10 == 1) {
                            u = y3.d(np4Var3);
                        } else {
                            u = u(np4Var3, y3, true);
                        }
                        np4VarArr[i13] = u;
                    }
                    r5cVarArr[i12] = new r5c(str4, np4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    np4Var2 = (i8 == 2 && oi7.i(y3.t)) ? null : null;
                    StringBuilder l = b00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    mp4 a = u(np4Var2, y3, false).a();
                    a.m = str4;
                    r5cVarArr[i12] = new r5c(sb, new np4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = n(r5cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            u0f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.W();
        }
    }

    public final void B() {
        this.s.g();
        wi5 wi5Var = this.d;
        kh0 kh0Var = wi5Var.o;
        if (kh0Var == null) {
            Uri uri = wi5Var.p;
            if (uri != null && uri.equals(wi5Var.q)) {
                wi5Var.g.i(wi5Var.p);
                return;
            }
            return;
        }
        throw kh0Var;
    }

    @Override
    public final void C() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void D(r5c[] r5cVarArr, int... iArr) {
        this.Z = n(r5cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ub5(this.c, (byte) 10));
        this.U = true;
    }

    public final void E() {
        for (xj5 xj5Var : this.M) {
            xj5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        yi5 yi5Var;
        boolean z2;
        boolean J;
        this.g0 = j;
        if (z()) {
            this.h0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.E;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                yi5Var = (yi5) arrayList.get(i);
                if (yi5Var.h == j) {
                    break;
                }
            }
        }
        yi5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                xj5 xj5Var = this.M[i2];
                if (yi5Var != null) {
                    J = xj5Var.I(yi5Var.g(i2));
                } else {
                    long f = f();
                    if (f != Long.MIN_VALUE && j >= f) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = xj5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        wz6 wz6Var = this.s;
        if (wz6Var.X()) {
            if (this.T) {
                for (xj5 xj5Var2 : this.M) {
                    xj5Var2.l();
                }
            }
            wz6Var.v();
            return true;
        }
        wz6Var.d = null;
        E();
        return true;
    }

    @Override
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        ai2 ai2Var = (ai2) wc6Var;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        if (i != 0) {
            v5b v5bVar = ai2Var.r;
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
        }
        this.w.v(new rc6(qc6Var), ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        xj5[] xj5VarArr;
        for (xj5 xj5Var : this.M) {
            xj5Var.G(true);
            wr3 wr3Var = xj5Var.h;
            if (wr3Var != null) {
                wr3Var.c(xj5Var.e);
                xj5Var.h = null;
                xj5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.uc6 c2(defpackage.wc6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj5.c2(wc6, long, long, java.io.IOException, int):uc6");
    }

    @Override
    public final boolean e() {
        return this.s.X();
    }

    @Override
    public final v5c e0(int i, int i2) {
        yi5 yi5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            u0f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : j(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.M;
                if (i4 >= r1.length) {
                    break;
                } else if (this.N[i4] == i) {
                    r5 = r1[i4];
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (r5 == 0) {
            if (this.m0) {
                return j(i, i2);
            }
            int length = this.M.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new xj5(this.e, this.h, this.n, this.K);
            r5.t = this.g0;
            if (z) {
                r5.L = this.o0;
                r5.C = true;
            }
            long j = this.n0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.p0 != null) {
                r5.F = yi5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            xj5[] xj5VarArr = this.M;
            String str = egc.a;
            ?? copyOf2 = Arrays.copyOf(xj5VarArr, xj5VarArr.length + 1);
            copyOf2[xj5VarArr.length] = r5;
            this.M = (xj5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (y(i2) > y(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 == 5) {
            wj5 wj5Var = this.Q;
            if (wj5Var == null) {
                wj5 wj5Var2 = new wj5(r5, this.x ? 1 : 0);
                this.Q = wj5Var2;
                return wj5Var2;
            }
            return wj5Var;
        }
        return r5;
    }

    @Override
    public final long f() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override
    public final void f0(wc6 wc6Var, long j, long j2) {
        ai2 ai2Var = (ai2) wc6Var;
        this.L = null;
        if (ai2Var instanceof si5) {
            si5 si5Var = (si5) ai2Var;
            byte[] bArr = si5Var.s;
            wi5 wi5Var = this.d;
            wi5Var.n = bArr;
            h44 h44Var = wi5Var.k;
            Uri uri = si5Var.b.a;
            byte[] bArr2 = si5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((ts4) h44Var.b).put(uri, bArr2);
        }
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.r.getClass();
        this.w.q(rc6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (!this.U) {
            ed6 ed6Var = new ed6();
            ed6Var.a = this.g0;
            r(new fd6(ed6Var));
            return;
        }
        this.c.h(this);
    }

    public final void g() {
        u0f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    public final boolean h(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj5.h(int):boolean");
    }

    public final s5c n(r5c[] r5cVarArr) {
        for (int i = 0; i < r5cVarArr.length; i++) {
            r5c r5cVar = r5cVarArr[i];
            np4[] np4VarArr = new np4[r5cVar.a];
            for (int i2 = 0; i2 < r5cVar.a; i2++) {
                np4 np4Var = r5cVar.d[i2];
                int x = this.h.x(np4Var);
                mp4 a = np4Var.a();
                a.W = x;
                np4VarArr[i2] = new np4(a);
            }
            r5cVarArr[i] = new r5c(r5cVar.b, np4VarArr);
        }
        return new s5c(r5cVarArr);
    }

    @Override
    public final boolean r(defpackage.fd6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj5.r(fd6):boolean");
    }

    @Override
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        yi5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (yi5) b00.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (xj5 xj5Var : this.M) {
                j = Math.max(j, xj5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void t(long j) {
        int size;
        wz6 wz6Var = this.s;
        if (!wz6Var.T() && !z()) {
            boolean X = wz6Var.X();
            boolean z = false;
            wi5 wi5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (X) {
                ai2 ai2Var = this.L;
                ai2Var.getClass();
                if (!(ai2Var instanceof yi5) || h(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || ai2Var.h < j2) {
                        if (wi5Var.o == null) {
                            z = wi5Var.s.g(j, ai2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    wz6Var.v();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && wi5Var.c((yi5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                v(size2);
            }
            int size3 = arrayList.size();
            if (wi5Var.o == null && wi5Var.s.length() >= 2) {
                size = wi5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((yi5) arrayList.get(min - 1)).h >= this.l0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                v(min);
            }
            if (z) {
                this.h0 = -9223372036854775807L;
                this.k0 = true;
            }
        }
    }

    public final void v(int i) {
        ArrayList arrayList;
        u0f.p(!this.s.X());
        while (true) {
            arrayList = this.E;
            if (i < arrayList.size()) {
                if (h(i)) {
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
        long j = x().n;
        yi5 yi5Var = (yi5) arrayList.get(i);
        egc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(yi5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, yi5Var.h);
        } else {
            ((yi5) wue.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.C(yi5Var.h, this.R, j);
    }

    @Override
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        ai2 ai2Var = (ai2) wc6Var;
        this.L = null;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.r.getClass();
        this.w.o(rc6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.h(this);
            }
        }
    }

    public final yi5 x() {
        return (yi5) b00.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void m0(r2a r2aVar) {
    }
}
