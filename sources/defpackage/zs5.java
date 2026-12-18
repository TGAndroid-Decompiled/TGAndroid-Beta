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
public final class zs5 implements km6, om6, ipa, re4, l9a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final ws5 J;
    public final ws5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public el2 O;
    public ys5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public xs5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public ew4 Z;
    public final String a;
    public ew4 a0;
    public final byte b;
    public boolean b0;
    public final hn4 c;
    public okc c0;
    public final xr5 d;
    public Set d0;
    public final re3 e;
    public int[] e0;
    public final ew4 f;
    public int f0;
    public boolean g0;
    public final dx3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final ax3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final ewe r;
    public vw3 r0;
    public final p97 s;
    public zr5 s0;
    public final lq w;
    public final boolean x;
    public final ty y;

    public zs5(String str, int i, hn4 hn4Var, xr5 xr5Var, Map map, re3 re3Var, long j, ew4 ew4Var, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, int i2, pp9 pp9Var) {
        p97 p97Var;
        this.a = str;
        this.b = i;
        this.c = hn4Var;
        this.d = xr5Var;
        this.N = map;
        this.e = re3Var;
        this.f = ew4Var;
        this.h = dx3Var;
        this.n = ax3Var;
        this.r = eweVar;
        this.w = lqVar;
        this.x = i2;
        if (pp9Var != null) {
            p97Var = new p97(pp9Var, (byte) 5);
        } else {
            p97Var = new p97("Loader:HlsSampleStreamWrapper");
        }
        this.s = p97Var;
        ty tyVar = new ty();
        tyVar.c = null;
        tyVar.b = false;
        tyVar.d = null;
        this.y = tyVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new ys5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) {
            public final zs5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                zs5 zs5Var = this.b;
                switch (b) {
                    case 0:
                        zs5Var.C();
                        return;
                    default:
                        for (ys5 ys5Var : zs5Var.P) {
                            ys5Var.K(zs5Var.o0);
                        }
                        zs5Var.W = true;
                        zs5Var.C();
                        return;
                }
            }
        };
        this.K = new Runnable(this) {
            public final zs5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                zs5 zs5Var = this.b;
                switch (b) {
                    case 0:
                        zs5Var.C();
                        return;
                    default:
                        for (ys5 ys5Var : zs5Var.P) {
                            ys5Var.K(zs5Var.o0);
                        }
                        zs5Var.W = true;
                        zs5Var.C();
                        return;
                }
            }
        };
        this.L = ovc.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static int A(int i) {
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

    public static eu3 k(int i, int i2) {
        v0e.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new eu3();
    }

    public static ew4 r(ew4 ew4Var, ew4 ew4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (ew4Var == null) {
            return ew4Var2;
        }
        String str = ew4Var.l;
        String str2 = ew4Var2.t;
        int h = ns7.h(str2);
        if (ovc.x(h, str) == 1) {
            b = ovc.y(h, str);
            str2 = ns7.d(b);
        } else {
            b = ns7.b(str, str2);
        }
        ew4Var2.o = ew4Var.o;
        ew4Var2.p = ew4Var.p;
        ew4Var2.q = ew4Var.q;
        ew4Var2.r = ew4Var.r;
        dw4 a = ew4Var2.a();
        a.a = ew4Var.a;
        a.b = ew4Var.b;
        a.c = uz5.q(ew4Var.c);
        a.d = ew4Var.d;
        a.e = ew4Var.e;
        a.f = ew4Var.f;
        if (z) {
            i = ew4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = ew4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = ew4Var.q;
        a.o = ew4Var.p;
        a.n = ew4Var.o;
        a.p = ew4Var.r;
        if (h == 2) {
            a.z = ew4Var.A;
            a.A = ew4Var.B;
            a.a(ew4Var.F);
        }
        if (str2 != null) {
            a.s = ns7.n(str2);
        }
        int i3 = ew4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        es7 es7Var = ew4Var.m;
        if (es7Var != null) {
            es7 es7Var2 = ew4Var2.m;
            if (es7Var2 != null) {
                es7Var = es7Var2.b(es7Var);
            }
            a.l = es7Var;
        }
        return new ew4(a);
    }

    public final boolean B() {
        if (this.k0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void C() {
        boolean z;
        int i;
        ew4 r;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (ys5 ys5Var : this.P) {
                if (ys5Var.y() == null) {
                    return;
                }
            }
            okc okcVar = this.c0;
            if (okcVar != null) {
                int i3 = okcVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ys5[] ys5VarArr = this.P;
                        if (i5 < ys5VarArr.length) {
                            ew4 y = ys5VarArr[i5].y();
                            y.getClass();
                            ew4 ew4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = ew4Var.t;
                            int h = ns7.h(str);
                            if (h != 3) {
                                if (h == ns7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == ew4Var.T) {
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
                    ((vs5) obj).c();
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
                ew4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (ns7.m(str3)) {
                    i9 = 2;
                } else if (!ns7.i(str3)) {
                    if (ns7.l(str3)) {
                        i9 = 3;
                    } else {
                        i9 = -2;
                    }
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            nkc nkcVar = this.d.i;
            int i10 = nkcVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            nkc[] nkcVarArr = new nkc[length];
            int i12 = 0;
            while (i12 < length) {
                ew4 y3 = this.P[i12].y();
                y3.getClass();
                ew4 ew4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    ew4[] ew4VarArr = new ew4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        ew4 ew4Var3 = nkcVar.d[i13];
                        if (i8 == 1 && ew4Var2 != null) {
                            ew4Var3 = ew4Var3.e(ew4Var2);
                        }
                        if (i10 == 1) {
                            r = y3.e(ew4Var3);
                        } else {
                            r = r(ew4Var3, y3, true);
                        }
                        ew4VarArr[i13] = r;
                    }
                    nkcVarArr[i12] = new nkc(str4, ew4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    ew4Var2 = (i8 == 2 && ns7.i(y3.t)) ? null : null;
                    StringBuilder l = y40.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    dw4 a = r(ew4Var2, y3, false).a();
                    a.m = str4;
                    nkcVarArr[i12] = new nkc(sb, new ew4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = p(nkcVarArr);
            if (this.d0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            nif.q(z);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.R0();
        }
    }

    public final void D() {
        this.s.g();
        xr5 xr5Var = this.d;
        fj0 fj0Var = xr5Var.o;
        if (fj0Var == null) {
            Uri uri = xr5Var.p;
            if (uri != null && uri.equals(xr5Var.q)) {
                xr5Var.g.i(xr5Var.p);
                return;
            }
            return;
        }
        throw fj0Var;
    }

    public final void E(nkc[] nkcVarArr, int... iArr) {
        this.c0 = p(nkcVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new ff5(this.c, (byte) 16));
        this.X = true;
    }

    @Override
    public final void E0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    public final void F() {
        for (ys5 ys5Var : this.P) {
            ys5Var.G(this.l0);
        }
        this.l0 = false;
    }

    @Override
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        el2 el2Var = (el2) nm6Var;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        if (i != 0) {
            sjb sjbVar = el2Var.r;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.w.v(new im6(hm6Var), el2Var.c, this.b, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, i);
    }

    public final boolean H(long j, boolean z) {
        zr5 zr5Var;
        boolean z2;
        boolean J;
        this.j0 = j;
        if (B()) {
            this.k0 = j;
            return true;
        }
        boolean z3 = this.d.r;
        ArrayList arrayList = this.H;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                zr5Var = (zr5) arrayList.get(i);
                if (zr5Var.h == j) {
                    break;
                }
            }
        }
        zr5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (int i2 = 0; i2 < length; i2++) {
                ys5 ys5Var = this.P[i2];
                if (zr5Var != null) {
                    J = ys5Var.I(zr5Var.f(i2));
                } else {
                    long i3 = i();
                    if (i3 != Long.MIN_VALUE && j >= i3) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = ys5Var.J(j, z2);
                }
                if (J || (!this.i0[i2] && this.g0)) {
                }
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        p97 p97Var = this.s;
        if (p97Var.c0()) {
            if (this.W) {
                for (ys5 ys5Var2 : this.P) {
                    ys5Var2.l();
                }
            }
            p97Var.o();
            return true;
        }
        p97Var.d = null;
        F();
        return true;
    }

    public final void I(long r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs5.I(long):void");
    }

    @Override
    public final rkc I1(int i, int i2) {
        zr5 zr5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            nif.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.Q[i3] = i;
                }
                r5 = this.Q[i3] == i ? this.P[i3] : k(i, i2);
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
                return k(i, i2);
            }
            int length = this.P.length;
            if (i2 == 1 || i2 == 2) {
                z = true;
            }
            r5 = new ys5(this.e, this.h, this.n, this.N);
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
                r5.F = zr5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            ys5[] ys5VarArr = this.P;
            String str = ovc.a;
            ?? copyOf2 = Arrays.copyOf(ys5VarArr, ys5VarArr.length + 1);
            copyOf2[ys5VarArr.length] = r5;
            this.P = (ys5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (A(i2) > A(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 == 5) {
            xs5 xs5Var = this.T;
            if (xs5Var == null) {
                xs5 xs5Var2 = new xs5(r5, this.x ? 1 : 0);
                this.T = xs5Var2;
                return xs5Var2;
            }
            return xs5Var;
        }
        return r5;
    }

    @Override
    public final defpackage.lm6 V(defpackage.nm6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs5.V(nm6, long, long, java.io.IOException, int):lm6");
    }

    @Override
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        nif.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override
    public final void d() {
        ys5[] ys5VarArr;
        for (ys5 ys5Var : this.P) {
            ys5Var.G(true);
            xw3 xw3Var = ys5Var.h;
            if (xw3Var != null) {
                xw3Var.c(ys5Var.e);
                ys5Var.h = null;
                ys5Var.g = null;
            }
        }
    }

    @Override
    public final boolean f() {
        return this.s.c0();
    }

    public final boolean g(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs5.g(int):boolean");
    }

    @Override
    public final long i() {
        if (B()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return z().n;
    }

    @Override
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        el2 el2Var = (el2) nm6Var;
        this.O = null;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.r.getClass();
        this.w.p(im6Var, el2Var.c, this.b, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n);
        if (!z) {
            if (B() || this.Y == 0) {
                F();
            }
            if (this.Y > 0) {
                this.c.V(this);
            }
        }
    }

    public final okc p(nkc[] nkcVarArr) {
        for (int i = 0; i < nkcVarArr.length; i++) {
            nkc nkcVar = nkcVarArr[i];
            ew4[] ew4VarArr = new ew4[nkcVar.a];
            for (int i2 = 0; i2 < nkcVar.a; i2++) {
                ew4 ew4Var = nkcVar.d[i2];
                int X0 = this.h.X0(ew4Var);
                dw4 a = ew4Var.a();
                a.W = X0;
                ew4VarArr[i2] = new ew4(a);
            }
            nkcVarArr[i] = new nkc(nkcVar.b, ew4VarArr);
        }
        return new okc(nkcVarArr);
    }

    @Override
    public final boolean u(defpackage.wm6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs5.u(wm6):boolean");
    }

    @Override
    public final long v() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.k0;
        }
        long j = this.j0;
        zr5 z = z();
        if (!z.b0) {
            ArrayList arrayList = this.H;
            if (arrayList.size() > 1) {
                z = (zr5) y40.g(2, arrayList);
            } else {
                z = null;
            }
        }
        if (z != null) {
            j = Math.max(j, z.n);
        }
        if (this.W) {
            for (ys5 ys5Var : this.P) {
                j = Math.max(j, ys5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void w(long j) {
        int size;
        p97 p97Var = this.s;
        if (!p97Var.Y() && !B()) {
            boolean c0 = p97Var.c0();
            boolean z = false;
            xr5 xr5Var = this.d;
            ArrayList arrayList = this.H;
            List list = this.I;
            if (c0) {
                el2 el2Var = this.O;
                el2Var.getClass();
                if (!(el2Var instanceof zr5) || g(arrayList.size() - 1)) {
                    long j2 = this.o0;
                    if (j2 == Long.MIN_VALUE || el2Var.h < j2) {
                        if (xr5Var.o == null) {
                            z = xr5Var.s.g(j, el2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    p97Var.o();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && xr5Var.c((zr5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                y(size2);
            }
            int size3 = arrayList.size();
            if (xr5Var.o == null && xr5Var.s.length() >= 2) {
                size = xr5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.o0 != Long.MIN_VALUE) {
                while (min > 0 && ((zr5) arrayList.get(min - 1)).h >= this.o0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                y(min);
            }
            if (z) {
                this.k0 = -9223372036854775807L;
                this.n0 = true;
            }
        }
    }

    @Override
    public final void x(nm6 nm6Var, long j, long j2) {
        el2 el2Var = (el2) nm6Var;
        this.O = null;
        if (el2Var instanceof tr5) {
            tr5 tr5Var = (tr5) el2Var;
            byte[] bArr = tr5Var.s;
            xr5 xr5Var = this.d;
            xr5Var.n = bArr;
            ah3 ah3Var = xr5Var.k;
            Uri uri = tr5Var.b.a;
            byte[] bArr2 = tr5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((uz4) ah3Var.a).put(uri, bArr2);
        }
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.r.getClass();
        this.w.r(im6Var, el2Var.c, this.b, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n);
        if (!this.X) {
            vm6 vm6Var = new vm6();
            vm6Var.a = this.j0;
            u(new wm6(vm6Var));
            return;
        }
        this.c.V(this);
    }

    public final void y(int i) {
        ArrayList arrayList;
        nif.q(!this.s.c0());
        while (true) {
            arrayList = this.H;
            if (i < arrayList.size()) {
                if (g(i)) {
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
        long j = z().n;
        zr5 zr5Var = (zr5) arrayList.get(i);
        ovc.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(zr5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, zr5Var.h);
        } else {
            ((zr5) kcf.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(zr5Var.h, this.U, j);
    }

    public final zr5 z() {
        return (zr5) y40.g(1, this.H);
    }

    @Override
    public final void S1(sfa sfaVar) {
    }
}
