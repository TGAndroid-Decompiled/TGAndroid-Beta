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
public final class yl5 implements we6, af6, cfa, ga4, oz9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final vl5 G;
    public final vl5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public gj2 L;
    public xl5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public wl5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public mr4 W;
    public mr4 X;
    public boolean Y;
    public g9c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final yi4 c;
    public int c0;
    public final wk5 d;
    public boolean d0;
    public final z17 e;
    public boolean[] e0;
    public final mr4 f;
    public boolean[] f0;
    public long g0;
    public final st3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final pt3 n;
    public long n0;
    public kt3 o0;
    public yk5 p0;
    public final fff r;
    public final z17 s;
    public final xp w;
    public final boolean x;
    public final ey y;

    public yl5(String str, int i, yi4 yi4Var, wk5 wk5Var, Map map, z17 z17Var, long j, mr4 mr4Var, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, int i2, gg9 gg9Var) {
        z17 z17Var2;
        this.a = str;
        this.b = i;
        this.c = yi4Var;
        this.d = wk5Var;
        this.K = map;
        this.e = z17Var;
        this.f = mr4Var;
        this.h = st3Var;
        this.n = pt3Var;
        this.r = fffVar;
        this.w = xpVar;
        this.x = i2;
        if (gg9Var != null) {
            z17Var2 = new z17(gg9Var, (byte) 5);
        } else {
            z17Var2 = new z17("Loader:HlsSampleStreamWrapper");
        }
        this.s = z17Var2;
        ey eyVar = new ey();
        eyVar.c = null;
        eyVar.b = false;
        eyVar.d = null;
        this.y = eyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new xl5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) {
            public final yl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                yl5 yl5Var = this.b;
                switch (b) {
                    case 0:
                        yl5Var.A();
                        return;
                    default:
                        for (xl5 xl5Var : yl5Var.M) {
                            xl5Var.K(yl5Var.l0);
                        }
                        yl5Var.T = true;
                        yl5Var.A();
                        return;
                }
            }
        };
        this.H = new Runnable(this) {
            public final yl5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                yl5 yl5Var = this.b;
                switch (b) {
                    case 0:
                        yl5Var.A();
                        return;
                    default:
                        for (xl5 xl5Var : yl5Var.M) {
                            xl5Var.K(yl5Var.l0);
                        }
                        yl5Var.T = true;
                        yl5Var.A();
                        return;
                }
            }
        };
        this.I = wjc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static rq3 m(int i, int i2) {
        qnd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new rq3();
    }

    public static mr4 u(mr4 mr4Var, mr4 mr4Var2, boolean z) {
        String b;
        int i;
        int i2;
        if (mr4Var == null) {
            return mr4Var2;
        }
        String str = mr4Var.l;
        String str2 = mr4Var2.t;
        int h = uk7.h(str2);
        if (wjc.v(h, str) == 1) {
            b = wjc.w(h, str);
            str2 = uk7.d(b);
        } else {
            b = uk7.b(str, str2);
        }
        mr4Var2.o = mr4Var.o;
        mr4Var2.p = mr4Var.p;
        mr4Var2.q = mr4Var.q;
        mr4Var2.r = mr4Var.r;
        lr4 a = mr4Var2.a();
        a.a = mr4Var.a;
        a.b = mr4Var.b;
        a.c = rs5.q(mr4Var.c);
        a.d = mr4Var.d;
        a.e = mr4Var.e;
        a.f = mr4Var.f;
        if (z) {
            i = mr4Var.i;
        } else {
            i = -1;
        }
        a.i = i;
        if (z) {
            i2 = mr4Var.j;
        } else {
            i2 = -1;
        }
        a.j = i2;
        a.k = b;
        a.q = mr4Var.q;
        a.o = mr4Var.p;
        a.n = mr4Var.o;
        a.p = mr4Var.r;
        if (h == 2) {
            a.z = mr4Var.A;
            a.A = mr4Var.B;
            a.a(mr4Var.F);
        }
        if (str2 != null) {
            a.s = uk7.n(str2);
        }
        int i3 = mr4Var.N;
        if (i3 != -1 && h == 1) {
            a.M = i3;
        }
        lk7 lk7Var = mr4Var.m;
        if (lk7Var != null) {
            lk7 lk7Var2 = mr4Var2.m;
            if (lk7Var2 != null) {
                lk7Var = lk7Var2.b(lk7Var);
            }
            a.l = lk7Var;
        }
        return new mr4(a);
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
        mr4 u;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (xl5 xl5Var : this.M) {
                if (xl5Var.y() == null) {
                    return;
                }
            }
            g9c g9cVar = this.Z;
            if (g9cVar != null) {
                int i3 = g9cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        xl5[] xl5VarArr = this.M;
                        if (i5 < xl5VarArr.length) {
                            mr4 y = xl5VarArr[i5].y();
                            y.getClass();
                            mr4 mr4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = mr4Var.t;
                            int h = uk7.h(str);
                            if (h != 3) {
                                if (h == uk7.h(str2)) {
                                    break;
                                }
                                i5++;
                            } else {
                                if (!Objects.equals(str, str2)) {
                                    continue;
                                } else if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == mr4Var.T) {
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
                    ((ul5) obj).b();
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
                mr4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (uk7.m(str3)) {
                    i9 = 2;
                } else if (!uk7.i(str3)) {
                    if (uk7.l(str3)) {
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
            f9c f9cVar = this.d.i;
            int i10 = f9cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            f9c[] f9cVarArr = new f9c[length];
            int i12 = 0;
            while (i12 < length) {
                mr4 y3 = this.M[i12].y();
                y3.getClass();
                mr4 mr4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    mr4[] mr4VarArr = new mr4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        mr4 mr4Var3 = f9cVar.d[i13];
                        if (i8 == 1 && mr4Var2 != null) {
                            mr4Var3 = mr4Var3.d(mr4Var2);
                        }
                        if (i10 == 1) {
                            u = y3.d(mr4Var3);
                        } else {
                            u = u(mr4Var3, y3, true);
                        }
                        mr4VarArr[i13] = u;
                    }
                    f9cVarArr[i12] = new f9c(str4, mr4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    mr4Var2 = (i8 == 2 && uk7.i(y3.t)) ? null : null;
                    StringBuilder l = a10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    lr4 a = u(mr4Var2, y3, false).a();
                    a.m = str4;
                    f9cVarArr[i12] = new f9c(sb, new mr4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(f9cVarArr);
            if (this.a0 == null) {
                z = 1;
            } else {
                z = i14;
            }
            q4f.p(z);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.z();
        }
    }

    @Override
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        wk5 wk5Var = this.d;
        ii0 ii0Var = wk5Var.o;
        if (ii0Var == null) {
            Uri uri = wk5Var.p;
            if (uri != null && uri.equals(wk5Var.q)) {
                wk5Var.g.i(wk5Var.p);
                return;
            }
            return;
        }
        throw ii0Var;
    }

    public final void D(f9c[] f9cVarArr, int... iArr) {
        this.Z = p(f9cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new xc5(this.c, (byte) 13));
        this.U = true;
    }

    public final void E() {
        for (xl5 xl5Var : this.M) {
            xl5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        yk5 yk5Var;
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
                yk5Var = (yk5) arrayList.get(i);
                if (yk5Var.h == j) {
                    break;
                }
            }
        }
        yk5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (int i2 = 0; i2 < length; i2++) {
                xl5 xl5Var = this.M[i2];
                if (yk5Var != null) {
                    J = xl5Var.I(yk5Var.g(i2));
                } else {
                    long e = e();
                    if (e != Long.MIN_VALUE && j >= e) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    J = xl5Var.J(j, z2);
                }
                if (J || (!this.f0[i2] && this.d0)) {
                }
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        z17 z17Var = this.s;
        if (z17Var.Z()) {
            if (this.T) {
                for (xl5 xl5Var2 : this.M) {
                    xl5Var2.l();
                }
            }
            z17Var.w();
            return true;
        }
        z17Var.d = null;
        E();
        return true;
    }

    @Override
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) ze6Var;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            h9b h9bVar = gj2Var.r;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        this.w.v(new ue6(te6Var), gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override
    public final void a() {
        this.I.post(this.G);
    }

    @Override
    public final void b() {
        xl5[] xl5VarArr;
        for (xl5 xl5Var : this.M) {
            xl5Var.G(true);
            mt3 mt3Var = xl5Var.h;
            if (mt3Var != null) {
                mt3Var.c(xl5Var.e);
                xl5Var.h = null;
                xl5Var.g = null;
            }
        }
    }

    @Override
    public final defpackage.xe6 d2(defpackage.ze6 r23, long r24, long r26, java.io.IOException r28, int r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.d2(ze6, long, long, java.io.IOException, int):xe6");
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
    public final j9c e0(int i, int i2) {
        yk5 yk5Var;
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        boolean z = false;
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            q4f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new xl5(this.e, this.h, this.n, this.K);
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
                r5.F = yk5Var.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            xl5[] xl5VarArr = this.M;
            String str = wjc.a;
            ?? copyOf2 = Arrays.copyOf(xl5VarArr, xl5VarArr.length + 1);
            copyOf2[xl5VarArr.length] = r5;
            this.M = (xl5[]) copyOf2;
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
            wl5 wl5Var = this.Q;
            if (wl5Var == null) {
                wl5 wl5Var2 = new wl5(r5, this.x ? 1 : 0);
                this.Q = wl5Var2;
                return wl5Var2;
            }
            return wl5Var;
        }
        return r5;
    }

    @Override
    public final boolean f() {
        return this.s.Z();
    }

    @Override
    public final void f0(ze6 ze6Var, long j, long j2) {
        gj2 gj2Var = (gj2) ze6Var;
        this.L = null;
        if (gj2Var instanceof sk5) {
            sk5 sk5Var = (sk5) gj2Var;
            byte[] bArr = sk5Var.s;
            wk5 wk5Var = this.d;
            wk5Var.n = bArr;
            qj4 qj4Var = wk5Var.k;
            Uri uri = sk5Var.b.a;
            byte[] bArr2 = sk5Var.x;
            bArr2.getClass();
            uri.getClass();
            byte[] bArr3 = (byte[]) ((su4) qj4Var.b).put(uri, bArr2);
        }
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.r.getClass();
        this.w.r(ue6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (!this.U) {
            hf6 hf6Var = new hf6();
            hf6Var.a = this.g0;
            r(new if6(hf6Var));
            return;
        }
        this.c.g(this);
    }

    public final void g() {
        q4f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    public final boolean i(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.i(int):boolean");
    }

    public final g9c p(f9c[] f9cVarArr) {
        for (int i = 0; i < f9cVarArr.length; i++) {
            f9c f9cVar = f9cVarArr[i];
            mr4[] mr4VarArr = new mr4[f9cVar.a];
            for (int i2 = 0; i2 < f9cVar.a; i2++) {
                mr4 mr4Var = f9cVar.d[i2];
                int x = this.h.x(mr4Var);
                lr4 a = mr4Var.a();
                a.W = x;
                mr4VarArr[i2] = new mr4(a);
            }
            f9cVarArr[i] = new f9c(f9cVar.b, mr4VarArr);
        }
        return new g9c(f9cVarArr);
    }

    @Override
    public final boolean r(defpackage.if6 r69) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl5.r(if6):boolean");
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
        yk5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            if (arrayList.size() > 1) {
                x = (yk5) a10.g(2, arrayList);
            } else {
                x = null;
            }
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (xl5 xl5Var : this.M) {
                j = Math.max(j, xl5Var.s());
            }
        }
        return j;
    }

    @Override
    public final void t(long j) {
        int size;
        z17 z17Var = this.s;
        if (!z17Var.V() && !z()) {
            boolean Z = z17Var.Z();
            boolean z = false;
            wk5 wk5Var = this.d;
            ArrayList arrayList = this.E;
            List list = this.F;
            if (Z) {
                gj2 gj2Var = this.L;
                gj2Var.getClass();
                if (!(gj2Var instanceof yk5) || i(arrayList.size() - 1)) {
                    long j2 = this.l0;
                    if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                        if (wk5Var.o == null) {
                            z = wk5Var.s.g(j, gj2Var, list);
                        }
                        if (!z) {
                            return;
                        }
                    }
                    z17Var.w();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0 && wk5Var.c((yk5) list.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < list.size()) {
                w(size2);
            }
            int size3 = arrayList.size();
            if (wk5Var.o == null && wk5Var.s.length() >= 2) {
                size = wk5Var.s.k(j, list);
            } else {
                size = list.size();
            }
            int min = Math.min(size3, size);
            if (this.l0 != Long.MIN_VALUE) {
                while (min > 0 && ((yk5) arrayList.get(min - 1)).h >= this.l0) {
                    min--;
                    z = true;
                }
            }
            if (min < arrayList.size()) {
                w(min);
            }
            if (z) {
                this.h0 = -9223372036854775807L;
                this.k0 = true;
            }
        }
    }

    @Override
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) ze6Var;
        this.L = null;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.r.getClass();
        this.w.p(ue6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (!z) {
            if (z() || this.V == 0) {
                E();
            }
            if (this.V > 0) {
                this.c.g(this);
            }
        }
    }

    public final void w(int i) {
        ArrayList arrayList;
        q4f.p(!this.s.Z());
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
        yk5 yk5Var = (yk5) arrayList.get(i);
        wjc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(yk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, yk5Var.h);
        } else {
            ((yk5) oye.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(yk5Var.h, this.R, j);
    }

    public final yk5 x() {
        return (yk5) a10.g(1, this.E);
    }

    public final boolean z() {
        if (this.h0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    @Override
    public final void m0(s5a s5aVar) {
    }
}
