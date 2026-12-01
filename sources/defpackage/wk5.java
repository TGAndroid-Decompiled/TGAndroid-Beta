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
public final class wk5 implements rd6, vd6, fda, n94, qx9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final tk5 G;
    public final tk5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public ti2 L;
    public vk5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public uk5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public kq4 W;
    public kq4 X;
    public boolean Y;
    public x6c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final uh4 c;
    public int c0;
    public final tj5 d;
    public boolean d0;
    public final v07 e;
    public boolean[] e0;
    public final kq4 f;
    public boolean[] f0;
    public long g0;
    public final xs3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final us3 n;
    public long n0;
    public ps3 o0;
    public wj5 p0;
    public final qcf r;
    public final v07 s;
    public final jp w;
    public final boolean x;
    public final px y;

    public wk5(String str, int i, uh4 uh4Var, tj5 tj5Var, Map map, v07 v07Var, long j, kq4 kq4Var, xs3 xs3Var, us3 us3Var, qcf qcfVar, jp jpVar, int i2, ke9 ke9Var) {
        v07 v07Var2;
        this.a = str;
        this.b = i;
        this.c = uh4Var;
        this.d = tj5Var;
        this.K = map;
        this.e = v07Var;
        this.f = kq4Var;
        this.h = xs3Var;
        this.n = us3Var;
        this.r = qcfVar;
        this.w = jpVar;
        this.x = i2;
        if (ke9Var != null) {
            v07Var2 = new v07(ke9Var, (byte) 5);
        } else {
            v07Var2 = new v07("Loader:HlsSampleStreamWrapper");
        }
        this.s = v07Var2;
        px pxVar = new px();
        pxVar.c = null;
        pxVar.b = false;
        pxVar.d = null;
        this.y = pxVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new vk5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final wk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wk5 wk5Var = this.b;
                switch (b) {
                    case 0:
                        wk5Var.A();
                        return;
                    default:
                        for (vk5 vk5Var : wk5Var.M) {
                            vk5Var.K(wk5Var.l0);
                        }
                        wk5Var.T = true;
                        wk5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final wk5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                wk5 wk5Var = this.b;
                switch (b) {
                    case 0:
                        wk5Var.A();
                        return;
                    default:
                        for (vk5 vk5Var : wk5Var.M) {
                            vk5Var.K(wk5Var.l0);
                        }
                        wk5Var.T = true;
                        wk5Var.A();
                        return;
                }
            }
        };
        this.I = jhc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static wp3 m(int i, int i2) {
        ald.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new wp3();
    }

    public static kq4 u(kq4 kq4Var, kq4 kq4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (kq4Var == null) {
            return kq4Var2;
        }
        String str = kq4Var.l;
        String str2 = kq4Var2.t;
        int h = pj7.h(str2);
        if (jhc.v(h, str) == 1) {
            b = jhc.w(h, str);
            str2 = pj7.d(b);
        } else {
            b = pj7.b(str, str2);
        }
        kq4Var2.o = kq4Var.o;
        kq4Var2.p = kq4Var.p;
        kq4Var2.q = kq4Var.q;
        kq4Var2.r = kq4Var.r;
        jq4 a = kq4Var2.a();
        a.a = kq4Var.a;
        a.b = kq4Var.b;
        a.c = pr5.q(kq4Var.c);
        a.d = kq4Var.d;
        a.e = kq4Var.e;
        a.f = kq4Var.f;
        if (z) {
            i = kq4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = kq4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = kq4Var.q;
        a.o = kq4Var.p;
        a.n = kq4Var.o;
        a.p = kq4Var.r;
        if (h == 2) {
            a.z = kq4Var.A;
            a.A = kq4Var.B;
            a.a(kq4Var.F);
        }
        if (str2 != null) {
            a.s = pj7.n(str2);
        }
        int i3 = kq4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        gj7 gj7Var = kq4Var.m;
        if (gj7Var != null) {
            gj7 gj7Var2 = kq4Var2.m;
            if (gj7Var2 != null) {
                gj7Var = gj7Var2.b(gj7Var);
            }
            a.l = gj7Var;
        }
        return new kq4(a);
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
        kq4 u;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (vk5 vk5Var : this.M) {
                if (vk5Var.y() == null) {
                    return;
                }
            }
            x6c x6cVar = this.Z;
            if (x6cVar != null) {
                int i3 = x6cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        vk5[] vk5VarArr = this.M;
                        if (i5 < vk5VarArr.length) {
                            kq4 y = vk5VarArr[i5].y();
                            y.getClass();
                            kq4 kq4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = kq4Var.t;
                            int h = pj7.h(str);
                            if (h != 3) {
                                if (h == pj7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == kq4Var.T) {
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
                    ((sk5) obj).b();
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
                kq4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (pj7.m(str3)) {
                    i9 = 2;
                } else if (!pj7.i(str3)) {
                    if (pj7.l(str3)) {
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
            w6c w6cVar = this.d.i;
            int i10 = w6cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            w6c[] w6cVarArr = new w6c[length];
            int i12 = 0;
            while (i12 < length) {
                kq4 y3 = this.M[i12].y();
                y3.getClass();
                kq4 kq4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    kq4[] kq4VarArr = new kq4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        kq4 kq4Var3 = w6cVar.d[i13];
                        if (i8 == 1 && kq4Var2 != null) {
                            kq4Var3 = kq4Var3.d(kq4Var2);
                        }
                        if (i10 == 1) {
                            u = y3.d(kq4Var3);
                        } else {
                            u = u(kq4Var3, y3, true);
                        }
                        kq4VarArr[i13] = u;
                    }
                    w6cVarArr[i12] = new w6c(str4, kq4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    kq4Var2 = (i8 == 2 && pj7.i(y3.t)) ? null : null;
                    StringBuilder l = m00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    jq4 a = u(kq4Var2, y3, false).a();
                    a.m = str4;
                    w6cVarArr[i12] = new w6c(sb, new kq4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(w6cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            x1f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.S();
        }
    }

    @Override
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        tj5 tj5Var = this.d;
        uh0 uh0Var = tj5Var.o;
        if (uh0Var == null) {
            Uri uri = tj5Var.p;
            if (uri != null && uri.equals(tj5Var.q)) {
                tj5Var.g.i(tj5Var.p);
                return;
            }
            return;
        }
        throw uh0Var;
    }

    public final void D(w6c[] w6cVarArr, int... iArr) {
        this.Z = p(w6cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new kc5(this.c, (byte) 11));
        this.U = true;
    }

    public final void E() {
        for (vk5 vk5Var : this.M) {
            vk5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        wj5 wj5Var;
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
                wj5Var = (wj5) arrayList.get(i);
                if (wj5Var.h == j) {
                    break;
                }
            }
        }
        wj5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                vk5 vk5Var = this.M[i2];
                if (wj5Var != null) {
                    J = vk5Var.I(wj5Var.g(i2));
                } else {
                    long e = e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = vk5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        v07 v07Var = this.s;
        if (v07Var.Z()) {
            if (this.T) {
                for (vk5 vk5Var2 : this.M) {
                    vk5Var2.l();
                }
            }
            v07Var.w();
            return true;
        }
        v07Var.d = null;
        E();
        return true;
    }

    @Override
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        ti2 ti2Var = (ti2) ud6Var;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        if (i != 0) {
            a7b a7bVar = ti2Var.r;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        this.w.u(new pd6(od6Var), ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        vk5[] vk5VarArr;
        for (vk5 vk5Var : this.M) {
            vk5Var.G(true);
            rs3 rs3Var = vk5Var.h;
            if (rs3Var != null) {
                rs3Var.c(vk5Var.e);
                vk5Var.h = null;
                vk5Var.g = null;
            }
        }
    }

    @Override
    public final a7c c0(int i, int i2) {
        wj5 wj5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            x1f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : m(i, i2);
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
                return m(i, i2);
            }
            int length = this.M.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new vk5(this.e, this.h, this.n, this.K);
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
                r5.F = wj5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            vk5[] vk5VarArr = this.M;
            String str = jhc.a;
            ?? copyOf2 = Arrays.copyOf(vk5VarArr, vk5VarArr.length + 1);
            copyOf2[vk5VarArr.length] = r5;
            this.M = (vk5[]) copyOf2;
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
            uk5 uk5Var = this.Q;
            if (uk5Var == null) {
                uk5 uk5Var2 = new uk5(r5, this.x ? 1 : 0);
                this.Q = uk5Var2;
                return uk5Var2;
            }
            return uk5Var;
        }
        return r5;
    }

    @Override
    public final long e() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override
    public final boolean f() {
        return this.s.Z();
    }

    @Override
    public final defpackage.sd6 f2(defpackage.ud6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk5.f2(ud6, long, long, java.io.IOException, int):sd6");
    }

    public final void g() {
        x1f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    @Override
    public final void g0(ud6 ud6Var, long j, long j2) {
        ti2 ti2Var = (ti2) ud6Var;
        this.L = null;
        if (ti2Var instanceof pj5) {
            pj5 pj5Var = (pj5) ti2Var;
            byte[] bArr = pj5Var.s;
            tj5 tj5Var = this.d;
            tj5Var.n = bArr;
            mi4 mi4Var = tj5Var.k;
            Uri uri = pj5Var.b.a;
            byte[] bArr2 = pj5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((qt4) mi4Var.b).put(uri, bArr2);
        }
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.r.getClass();
        this.w.q(pd6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (!this.U) {
            ce6 ce6Var = new ce6();
            ce6Var.a = this.g0;
            r(new de6(ce6Var));
            return;
        }
        this.c.z(this);
    }

    public final boolean i(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk5.i(int):boolean");
    }

    public final x6c p(w6c[] w6cVarArr) {
        for (int i = 0; i < w6cVarArr.length; i++) {
            w6c w6cVar = w6cVarArr[i];
            kq4[] kq4VarArr = new kq4[w6cVar.a];
            for (int i2 = 0; i2 < w6cVar.a; i2++) {
                kq4 kq4Var = w6cVar.d[i2];
                int x = this.h.x(kq4Var);
                jq4 a = kq4Var.a();
                a.W = x;
                kq4VarArr[i2] = new kq4(a);
            }
            w6cVarArr[i] = new w6c(w6cVar.b, kq4VarArr);
        }
        return new x6c(w6cVarArr);
    }

    @Override
    public final boolean r(defpackage.de6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk5.r(de6):boolean");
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
        wj5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (wj5) m00.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (vk5 vk5Var : this.M) {
                j = Math.max(j, vk5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void t(long j) {
        int size;
        v07 v07Var = this.s;
        if (!v07Var.V() && !z()) {
            boolean Z = v07Var.Z();
            boolean z = false;
            tj5 tj5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Z) {
                ti2 ti2Var = this.L;
                ti2Var.getClass();
                if (!(ti2Var instanceof wj5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || ti2Var.h < j2) {
                        if (tj5Var.o == null) {
                            z = tj5Var.s.g(j, ti2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    v07Var.w();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && tj5Var.c((wj5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                v(size2);
            }
            int size3 = arrayList.size();
            if (tj5Var.o == null && tj5Var.s.length() >= 2) {
                size = tj5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((wj5) arrayList.get(min - 1)).h >= this.l0) {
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
        x1f.p(!this.s.Z());
        while (true) {
            arrayList = this.E;
            if (i < arrayList.size()) {
                if (i(i)) {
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
        wj5 wj5Var = (wj5) arrayList.get(i);
        jhc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(wj5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, wj5Var.h);
        } else {
            ((wj5) zve.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(wj5Var.h, this.R, j);
    }

    @Override
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        ti2 ti2Var = (ti2) ud6Var;
        this.L = null;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.r.getClass();
        this.w.o(pd6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.z(this);
            }
        }
    }

    public final wj5 x() {
        return (wj5) m00.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void f0(t3a t3aVar) {
    }
}
