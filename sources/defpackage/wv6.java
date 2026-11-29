package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
public final class wv6 {
    public final in6 a;
    public final Object b;
    public final tv9[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public xv6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final vh0[] j;
    public final ue3 k;
    public final f27 l;
    public wv6 m;
    public v4c n;
    public e5c o;
    public long p;

    public wv6(vh0[] vh0VarArr, long j, ue3 ue3Var, oz6 oz6Var, f27 f27Var, xv6 xv6Var, e5c e5cVar) {
        this.j = vh0VarArr;
        this.p = j;
        this.k = ue3Var;
        this.l = f27Var;
        s17 s17Var = xv6Var.a;
        Object obj = s17Var.a;
        this.b = obj;
        this.g = xv6Var;
        this.n = v4c.d;
        this.o = e5cVar;
        this.c = new tv9[vh0VarArr.length];
        this.h = new boolean[vh0VarArr.length];
        this.i = new boolean[vh0VarArr.length];
        long j2 = xv6Var.b;
        f27Var.getClass();
        int i = dj8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        s17 a = s17Var.a(pair.second);
        e27 e27Var = (e27) f27Var.e.get(obj2);
        e27Var.getClass();
        f27Var.h.add(e27Var);
        d27 d27Var = (d27) f27Var.g.get(e27Var);
        if (d27Var != null) {
            d27Var.a.f(d27Var.b);
        }
        e27Var.c.add(a);
        in6 c = e27Var.a.c(a, oz6Var, j2);
        f27Var.d.put(c, e27Var);
        f27Var.c();
        this.a = c;
    }

    public final long a(e5c e5cVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        vh0[] vh0VarArr;
        boolean[] zArr3;
        tv9[] tv9VarArr;
        boolean z2;
        h84[] h84VarArr = (h84[]) e5cVar.d;
        int i = 0;
        while (true) {
            int i2 = e5cVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !e5cVar.p(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            vh0VarArr = this.j;
            int length = vh0VarArr.length;
            zArr3 = zArr2;
            tv9VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (vh0VarArr[i3].b == -2) {
                tv9VarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = e5cVar;
        c();
        long c = this.a.c(h84VarArr, zArr3, tv9VarArr, zArr, j);
        for (int i4 = 0; i4 < vh0VarArr.length; i4++) {
            if (vh0VarArr[i4].b == -2 && this.o.q(i4)) {
                tv9VarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < tv9VarArr.length; i5++) {
            if (tv9VarArr[i5] != 0) {
                kze.p(e5cVar.q(i5));
                if (vh0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (h84VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kze.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                e5c e5cVar = this.o;
                if (i < e5cVar.b) {
                    boolean q = e5cVar.q(i);
                    h84 h84Var = ((h84[]) this.o.d)[i];
                    if (q && h84Var != null) {
                        h84Var.l();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void c() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                e5c e5cVar = this.o;
                if (i < e5cVar.b) {
                    boolean q = e5cVar.q(i);
                    h84 h84Var = ((h84[]) this.o.d)[i];
                    if (q && h84Var != null) {
                        h84Var.enable();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final long d() {
        long j;
        if (!this.e) {
            return this.g.b;
        }
        if (this.f) {
            j = this.a.t();
        } else {
            j = Long.MIN_VALUE;
        }
        if (j == Long.MIN_VALUE) {
            return this.g.e;
        }
        return j;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, cvb cvbVar, boolean z) {
        this.e = true;
        this.n = this.a.q();
        e5c j = j(f, cvbVar, z);
        xv6 xv6Var = this.g;
        long j2 = xv6Var.b;
        long j3 = xv6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        xv6 xv6Var2 = this.g;
        this.p = (xv6Var2.b - a) + j4;
        this.g = xv6Var2.b(a, xv6Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            if (!this.f || this.a.t() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            if (g() || d() - this.g.b >= -9223372036854775807L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i() {
        b();
        f27 f27Var = this.l;
        in6 in6Var = this.a;
        try {
            IdentityHashMap identityHashMap = f27Var.d;
            e27 e27Var = (e27) identityHashMap.remove(in6Var);
            e27Var.getClass();
            e27Var.a.o(in6Var);
            e27Var.c.remove(in6Var.a);
            if (!identityHashMap.isEmpty()) {
                f27Var.c();
            }
            f27Var.d(e27Var);
        } catch (RuntimeException e) {
            rid.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final e5c j(float f, cvb cvbVar, boolean z) {
        int i;
        pe3 pe3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        pe3 pe3Var2;
        int i3;
        g84[] g84VarArr;
        String str2;
        int[] iArr2;
        v4c[] v4cVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        tb3 tb3Var;
        bc9 f2;
        bc9 f3;
        h84[] h84VarArr;
        bc9 bc9Var;
        wh0 naVar;
        int i6;
        int[] iArr5;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i7;
        boolean z3;
        Context context2;
        int[] iArr6;
        ue3 ue3Var = this.k;
        vh0[] vh0VarArr = this.j;
        v4c v4cVar = this.n;
        ue3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[vh0VarArr.length + 1];
        int length = vh0VarArr.length + 1;
        u4c[][] u4cVarArr = new u4c[length];
        int[][][] iArr8 = new int[vh0VarArr.length + 1][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = v4cVar.a;
            u4cVarArr[i9] = new u4c[i10];
            iArr8[i9] = new int[i10];
        }
        int length2 = vh0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = vh0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < v4cVar.a) {
            u4c a = v4cVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = vh0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < vh0VarArr.length) {
                vh0 vh0Var = vh0VarArr[i15];
                v4c v4cVar2 = v4cVar;
                int[] iArr10 = iArr7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, vh0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i14 : 0;
                if (i17 > i16 || (i17 == i16 && i13 != 0 && i14 == 0 && i19 != 0)) {
                    i16 = i17;
                    i14 = i19;
                    length3 = i15;
                }
                i15++;
                v4cVar = v4cVar2;
                iArr7 = iArr10;
            }
            v4c v4cVar3 = v4cVar;
            int[] iArr11 = iArr7;
            if (length3 == vh0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                vh0 vh0Var2 = vh0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i20 = 0; i20 < a.a; i20++) {
                    iArr12[i20] = vh0Var2.G(a.d[i20]);
                }
                iArr6 = iArr12;
            }
            int i21 = iArr11[length3];
            u4cVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            v4cVar = v4cVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        v4c[] v4cVarArr2 = new v4c[vh0VarArr.length];
        String[] strArr = new String[vh0VarArr.length];
        int[] iArr14 = new int[vh0VarArr.length];
        for (int i23 = 0; i23 < vh0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            v4cVarArr2[i23] = new v4c((u4c[]) ifc.V(i24, u4cVarArr[i23]));
            iArr8[i23] = (int[][]) ifc.V(i24, iArr8[i23]);
            strArr[i23] = vh0VarArr[i23].l();
            iArr14[i23] = vh0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        sv4 sv4Var = new sv4(iArr15, v4cVarArr2, iArr9, iArr8, new v4c((u4c[]) ifc.V(iArr13[vh0VarArr.length], u4cVarArr[vh0VarArr.length])));
        ue3Var.h = Thread.currentThread();
        Boolean bool = ue3Var.k;
        if (bool == null && (context2 = ue3Var.d) != null) {
            bool = Boolean.valueOf(ifc.Q(context2));
            ue3Var.k = bool;
        }
        if (ue3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && ue3Var.i == null) {
            ue3Var.i = new ira(ue3Var.d, new ke3(ue3Var, (byte) 0), bool);
        }
        int i25 = sv4Var.a;
        g84[] g84VarArr2 = new g84[i25];
        ue3.c(sv4Var, ue3Var.g, g84VarArr2);
        ue3.a(sv4Var, ue3Var.g, g84VarArr2);
        ue3.b(sv4Var, ue3Var.g, g84VarArr2);
        pe3 pe3Var3 = ue3Var.g;
        Context context3 = ue3Var.d;
        int i26 = sv4Var.a;
        Pair e = ue3.e(g84VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                } else if (2 == iArr15[i27] && v4cVarArr2[i27].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                } else {
                    i27++;
                }
            }
            i = i26;
            pe3Var = pe3Var3;
            i2 = i7;
            context = context3;
            iArr = iArr9;
            z2 = true;
            Pair l3 = ue3.l(1, sv4Var, iArr8, new ah(ue3Var, pe3Var, z3, iArr9, (byte) 3), new k13((byte) 7));
            if (l3 != null) {
                g84VarArr2[((Integer) l3.second).intValue()] = (g84) l3.first;
            }
            e = l3;
        } else {
            i = i26;
            pe3Var = pe3Var3;
            z2 = true;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            g84 g84Var = (g84) e.first;
            str = g84Var.a.d[g84Var.b[0]].d;
        }
        Pair e2 = ue3.e(g84VarArr2, i2);
        Pair e3 = ue3.e(g84VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (pe3Var.w.a == i2) {
                int i28 = i;
                pe3Var2 = pe3Var;
                i3 = i28;
                g84VarArr = g84VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!pe3Var.k || context == null) ? null : ifc.y(context);
                g84VarArr = g84VarArr2;
                int i29 = i;
                pe3Var2 = pe3Var;
                i3 = i29;
                str2 = str;
                l2 = ue3.l(i2, sv4Var, iArr8, new ou(pe3Var2, str, iArr, y, (byte) 11), new k13((byte) 6));
            }
            Pair l4 = ((pe3Var2.E || l2 == null) && pe3Var2.w.a != i2) ? ue3.l(4, sv4Var, iArr8, new uh2(pe3Var2, (byte) 22), new k13((byte) 5)) : null;
            if (l4 != null) {
                g84VarArr[((Integer) l4.second).intValue()] = (g84) l4.first;
            } else if (l2 != null) {
                g84VarArr[((Integer) l2.second).intValue()] = (g84) l2.first;
            }
        } else {
            int i30 = i;
            pe3Var2 = pe3Var;
            i3 = i30;
            g84VarArr = g84VarArr2;
            str2 = str;
        }
        if (ue3.e(g84VarArr, 3) == null) {
            if (pe3Var2.w.a == 2) {
                l = null;
            } else {
                if (!pe3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = ifc.a;
                    str3 = locale.toLanguageTag();
                }
                l = ue3.l(3, sv4Var, iArr8, new kv2(pe3Var2, str2, str3, (byte) 5), new k13((byte) 8));
            }
            if (l != null) {
                g84VarArr[((Integer) l.second).intValue()] = (g84) l.first;
            }
        }
        int a2 = ow6.a(0, 0, 0, 0);
        if (pe3Var2.w.a == 2) {
            iArr2 = iArr15;
            v4cVarArr = v4cVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = wq5.c;
            ?? cq5Var = new cq5(4);
            int i32 = 0;
            while (i32 < i25) {
                g84 g84Var2 = g84VarArr[i32];
                if (g84Var2 != null) {
                    u4c u4cVar = g84Var2.a;
                    if (!pe3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!pe3Var2.I.contains(Integer.valueOf(u4cVar.c))) {
                            cq5Var.f(u4cVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = g84Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = u4cVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        cq5Var.c(str5);
                                    }
                                    i33++;
                                    iArr15 = iArr4;
                                }
                            }
                            i32 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i32 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i32;
                iArr4 = iArr15;
                i32 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            wq5 g = cq5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    v4c v4cVar4 = v4cVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < v4cVar4.a) {
                        u4c a3 = v4cVar4.a(i35);
                        arrayList.add(a3);
                        v4c[] v4cVarArr3 = v4cVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        v4c v4cVar5 = v4cVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        v4cVar4 = v4cVar5;
                        v4cVarArr2 = v4cVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                v4cVarArr2 = v4cVarArr2;
                iArr8 = iArr8;
            }
            v4cVarArr = v4cVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            u4c[] u4cVarArr2 = new u4c[size];
            kze.p(arrayList.size() == size);
            arrayList.toArray(u4cVarArr2);
            v4c v4cVar6 = new v4c(u4cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            kze.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    g84 k = ue3.k(v4cVar6, iArr19, pe3Var2);
                    g84VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[v4cVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && g84VarArr[i38] == null) {
                g84VarArr[i38] = ue3.k(v4cVarArr[i38], iArr3[i38], pe3Var2);
            }
        }
        ue3.c(sv4Var, ue3Var.g, g84VarArr);
        ue3.a(sv4Var, ue3Var.g, g84VarArr);
        ue3.b(sv4Var, ue3Var.g, g84VarArr);
        odf odfVar = ue3Var.e;
        tb3 tb3Var2 = ue3Var.b;
        tb3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (g84 g84Var3 : g84VarArr) {
            if (g84Var3 != null && g84Var3.b.length > 1) {
                hq5 p = kq5.p();
                p.c(new ma(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = g84VarArr.length;
        long[][] jArr = new long[length4];
        for (int i40 = 0; i40 < g84VarArr.length; i40++) {
            g84 g84Var4 = g84VarArr[i40];
            if (g84Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = g84Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = g84Var4.a.d[iArr20[i41]].k;
                    long[] jArr2 = jArr[i40];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i41] = j;
                }
                Arrays.sort(jArr[i40]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i42 = 0; i42 < length4; i42++) {
            long[] jArr4 = jArr[i42];
            jArr3[i42] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        na.v(arrayList3, jArr3);
        qzd.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(vm7.b);
        ?? obj = new Object();
        qzd.b(2, "expectedValuesPerKey");
        kl7 kl7Var = new kl7(treeMap);
        kl7Var.h = obj;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr5 = jArr[i43];
                if (jArr5.length <= 1) {
                    tb3Var = tb3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    tb3Var = tb3Var2;
                    int i44 = 0;
                    while (true) {
                        long[] jArr6 = jArr[i43];
                        i6 = length4;
                        double d = 0.0d;
                        iArr5 = iArr21;
                        if (i44 >= jArr6.length) {
                            break;
                        }
                        long j2 = jArr6[i44];
                        if (j2 != -1) {
                            d = Math.log(j2);
                        }
                        dArr[i44] = d;
                        i44++;
                        length4 = i6;
                        iArr21 = iArr5;
                    }
                    int i45 = length5 - 1;
                    double d2 = dArr[i45] - dArr[0];
                    int i46 = 0;
                    while (i46 < i45) {
                        double d3 = dArr[i46];
                        int i47 = i46 + 1;
                        Double valueOf = Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i47]) * 0.5d) - dArr[0]) / d2);
                        Integer valueOf2 = Integer.valueOf(i43);
                        double d4 = d2;
                        Map map = kl7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = kl7Var.m();
                            if (m.add(valueOf2)) {
                                kl7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                c17.c("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            kl7Var.f++;
                        }
                        i46 = i47;
                        d2 = d4;
                    }
                    continue;
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                tb3Var2 = tb3Var;
            } else {
                tb3Var = tb3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = kl7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(kl7Var, (byte) 1);
                    kl7Var.c = collection2;
                }
                kq5 q = kq5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    na.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < g84VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                na.v(arrayList3, jArr3);
                hq5 p2 = kq5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    hq5 hq5Var = (hq5) arrayList3.get(i51);
                    if (hq5Var == null) {
                        f3 = bc9.e;
                    } else {
                        f3 = hq5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        h84[] h84VarArr2 = new h84[g84VarArr.length];
        for (int i52 = 0; i52 < g84VarArr.length; i52++) {
            g84 g84Var5 = g84VarArr[i52];
            if (g84Var5 != null) {
                int[] iArr23 = g84Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    u4c u4cVar2 = g84Var5.a;
                    if (length6 == 1) {
                        naVar = new wh0(0, u4cVar2, new int[]{iArr23[0]});
                    } else {
                        naVar = new na(u4cVar2, iArr23, tb3Var, 10000L, 25000L, 25000L, (kq5) f2.get(i52));
                    }
                    h84VarArr2[i52] = naVar;
                }
            }
        }
        id9[] id9VarArr = new id9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            id9VarArr[i53] = (ue3Var.g.E0.get(i53) || ue3Var.g.I.contains(Integer.valueOf(((int[]) sv4Var.b)[i53])) || (((int[]) sv4Var.b)[i53] != -2 && h84VarArr2[i53] == null)) ? null : id9.c;
        }
        ue3Var.g.getClass();
        pe3 pe3Var4 = ue3Var.g;
        if (pe3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < sv4Var.a) {
                    int i57 = ((int[]) sv4Var.b)[i54];
                    h84 h84Var = h84VarArr2[i54];
                    if (i57 != 1) {
                        if (h84Var != null) {
                            break;
                        }
                    } else if (h84Var != null && h84Var.length() == 1) {
                        if (ue3.j(pe3Var4, iArr3[i54][((v4c[]) sv4Var.c)[i54].b(h84Var.c())][h84Var.j(0)], h84Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = pe3Var4.w.b ? 1 : 2;
                    id9 id9Var = id9VarArr[i56];
                    id9VarArr[i56] = new id9(i58, id9Var != null && id9Var.b);
                }
            }
        }
        Pair create = Pair.create(id9VarArr, h84VarArr2);
        h84[] h84VarArr3 = (h84[]) create.second;
        int length7 = h84VarArr3.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < h84VarArr3.length; i59++) {
            h84 h84Var2 = h84VarArr3[i59];
            if (h84Var2 != null) {
                bc9Var = kq5.u(h84Var2);
            } else {
                iq5 iq5Var = kq5.b;
                bc9Var = bc9.e;
            }
            listArr[i59] = bc9Var;
        }
        ?? cq5Var2 = new cq5(4);
        int i60 = 0;
        while (true) {
            int i61 = sv4Var.a;
            v4c[] v4cVarArr4 = (v4c[]) sv4Var.c;
            if (i60 >= i61) {
                break;
            }
            v4c v4cVar7 = v4cVarArr4[i60];
            int i62 = 0;
            while (i62 < v4cVar7.a) {
                u4c a4 = v4cVar7.a(i62);
                int i63 = v4cVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) sv4Var.e)[i60][i62][i65] & 7) == 4) {
                        iArr24[i64] = i65;
                        i64++;
                    }
                    i65++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i64);
                int i66 = 16;
                int i67 = i60;
                String str7 = null;
                int i68 = 0;
                boolean z4 = false;
                int i69 = 0;
                while (i68 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = v4cVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) sv4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) sv4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) sv4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        v4c v4cVar8 = v4cVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                h84 h84Var3 = (h84) list.get(i75);
                                int i76 = i75;
                                if (h84Var3.c().equals(a4) && h84Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        v4cVar7 = v4cVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    v4cVar7 = v4cVar7;
                }
                cq5Var2.c(new f5c(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                v4cVar7 = v4cVar7;
            }
            i60++;
        }
        v4c v4cVar9 = (v4c) sv4Var.f;
        for (int i77 = 0; i77 < v4cVar9.a; i77++) {
            u4c a5 = v4cVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            cq5Var2.c(new f5c(a5, false, iArr27, new boolean[a5.a]));
        }
        e5c e5cVar = new e5c((id9[]) create.first, (h84[]) create.second, new g5c(cq5Var2.f()), sv4Var);
        for (int i78 = 0; i78 < e5cVar.b; i78++) {
            boolean q2 = e5cVar.q(i78);
            h84[] h84VarArr4 = (h84[]) e5cVar.d;
            if (q2) {
                kze.p(h84VarArr4[i78] != null || this.j[i78].b == -2);
            } else {
                kze.p(h84VarArr4[i78] == null);
            }
        }
        for (h84 h84Var4 : (h84[]) e5cVar.d) {
            if (h84Var4 != null) {
                h84Var4.q(f);
                h84Var4.h(z);
            }
        }
        return e5cVar;
    }
}
