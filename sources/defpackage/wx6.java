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
public final class wx6 {
    public final jp6 a;
    public final Object b;
    public final ky9[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public xx6 g;
    public final boolean[] h;
    public final boolean[] i;
    public final th0[] j;
    public final mf3 k;
    public final g47 l;
    public wx6 m;
    public s7c n;
    public b8c o;
    public long p;

    public wx6(th0[] th0VarArr, long j, mf3 mf3Var, p17 p17Var, g47 g47Var, xx6 xx6Var, b8c b8cVar) {
        this.j = th0VarArr;
        this.p = j;
        this.k = mf3Var;
        this.l = g47Var;
        t37 t37Var = xx6Var.a;
        Object obj = t37Var.a;
        this.b = obj;
        this.g = xx6Var;
        this.n = s7c.d;
        this.o = b8cVar;
        this.c = new ky9[th0VarArr.length];
        this.h = new boolean[th0VarArr.length];
        this.i = new boolean[th0VarArr.length];
        long j2 = xx6Var.b;
        g47Var.getClass();
        int i = xl8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        t37 a = t37Var.a(pair.second);
        f47 f47Var = (f47) g47Var.e.get(obj2);
        f47Var.getClass();
        g47Var.h.add(f47Var);
        e47 e47Var = (e47) g47Var.g.get(f47Var);
        if (e47Var != null) {
            e47Var.a.f(e47Var.b);
        }
        f47Var.c.add(a);
        jp6 c = f47Var.a.c(a, p17Var, j2);
        g47Var.d.put(c, f47Var);
        g47Var.c();
        this.a = c;
    }

    public final long a(b8c b8cVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        th0[] th0VarArr;
        boolean[] zArr3;
        ky9[] ky9VarArr;
        boolean z2;
        g94[] g94VarArr = (g94[]) b8cVar.d;
        int i = 0;
        while (true) {
            int i2 = b8cVar.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !b8cVar.p(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            th0VarArr = this.j;
            int length = th0VarArr.length;
            zArr3 = zArr2;
            ky9VarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (th0VarArr[i3].b == -2) {
                ky9VarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = b8cVar;
        c();
        long c = this.a.c(g94VarArr, zArr3, ky9VarArr, zArr, j);
        for (int i4 = 0; i4 < th0VarArr.length; i4++) {
            if (th0VarArr[i4].b == -2 && this.o.q(i4)) {
                ky9VarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < ky9VarArr.length; i5++) {
            if (ky9VarArr[i5] != 0) {
                v2f.p(b8cVar.q(i5));
                if (th0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (g94VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v2f.p(z2);
            }
        }
        return c;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                b8c b8cVar = this.o;
                if (i < b8cVar.b) {
                    boolean q = b8cVar.q(i);
                    g94 g94Var = ((g94[]) this.o.d)[i];
                    if (q && g94Var != null) {
                        g94Var.l();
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
                b8c b8cVar = this.o;
                if (i < b8cVar.b) {
                    boolean q = b8cVar.q(i);
                    g94 g94Var = ((g94[]) this.o.d)[i];
                    if (q && g94Var != null) {
                        g94Var.enable();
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
            j = this.a.s();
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

    public final void f(float f, wxb wxbVar, boolean z) {
        this.e = true;
        this.n = this.a.q();
        b8c j = j(f, wxbVar, z);
        xx6 xx6Var = this.g;
        long j2 = xx6Var.b;
        long j3 = xx6Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        xx6 xx6Var2 = this.g;
        this.p = (xx6Var2.b - a) + j4;
        this.g = xx6Var2.b(a, xx6Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            if (!this.f || this.a.s() == Long.MIN_VALUE) {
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
        g47 g47Var = this.l;
        jp6 jp6Var = this.a;
        try {
            IdentityHashMap identityHashMap = g47Var.d;
            f47 f47Var = (f47) identityHashMap.remove(jp6Var);
            f47Var.getClass();
            f47Var.a.o(jp6Var);
            f47Var.c.remove(jp6Var.a);
            if (!identityHashMap.isEmpty()) {
                g47Var.c();
            }
            g47Var.d(f47Var);
        } catch (RuntimeException e) {
            amd.d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final b8c j(float f, wxb wxbVar, boolean z) {
        int i;
        hf3 hf3Var;
        boolean z2;
        int i2;
        int[] iArr;
        Context context;
        String str;
        hf3 hf3Var2;
        int i3;
        f94[] f94VarArr;
        String str2;
        int[] iArr2;
        s7c[] s7cVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        lc3 lc3Var;
        te9 f2;
        te9 f3;
        g94[] g94VarArr;
        te9 te9Var;
        uh0 naVar;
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
        mf3 mf3Var = this.k;
        th0[] th0VarArr = this.j;
        s7c s7cVar = this.n;
        mf3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[th0VarArr.length + 1];
        int length = th0VarArr.length + 1;
        r7c[][] r7cVarArr = new r7c[length];
        int[][][] iArr8 = new int[th0VarArr.length + 1][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = s7cVar.a;
            r7cVarArr[i9] = new r7c[i10];
            iArr8[i9] = new int[i10];
        }
        int length2 = th0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = th0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < s7cVar.a) {
            r7c a = s7cVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = th0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i15 < th0VarArr.length) {
                th0 th0Var = th0VarArr[i15];
                s7c s7cVar2 = s7cVar;
                int[] iArr10 = iArr7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, th0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i14 : 0;
                if (i17 > i16 || (i17 == i16 && i13 != 0 && i14 == 0 && i19 != 0)) {
                    i16 = i17;
                    i14 = i19;
                    length3 = i15;
                }
                i15++;
                s7cVar = s7cVar2;
                iArr7 = iArr10;
            }
            s7c s7cVar3 = s7cVar;
            int[] iArr11 = iArr7;
            if (length3 == th0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                th0 th0Var2 = th0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i20 = 0; i20 < a.a; i20++) {
                    iArr12[i20] = th0Var2.G(a.d[i20]);
                }
                iArr6 = iArr12;
            }
            int i21 = iArr11[length3];
            r7cVarArr[length3][i21] = a;
            iArr8[length3][i21] = iArr6;
            iArr11[length3] = i21 + 1;
            i12++;
            s7cVar = s7cVar3;
            iArr7 = iArr11;
            i8 = i14;
        }
        int[] iArr13 = iArr7;
        int i22 = i8;
        s7c[] s7cVarArr2 = new s7c[th0VarArr.length];
        String[] strArr = new String[th0VarArr.length];
        int[] iArr14 = new int[th0VarArr.length];
        for (int i23 = 0; i23 < th0VarArr.length; i23++) {
            int i24 = iArr13[i23];
            s7cVarArr2[i23] = new s7c((r7c[]) hic.V(i24, r7cVarArr[i23]));
            iArr8[i23] = (int[][]) hic.V(i24, iArr8[i23]);
            strArr[i23] = th0VarArr[i23].l();
            iArr14[i23] = th0VarArr[i23].b;
        }
        int[] iArr15 = iArr14;
        kx4 kx4Var = new kx4(iArr15, s7cVarArr2, iArr9, iArr8, new s7c((r7c[]) hic.V(iArr13[th0VarArr.length], r7cVarArr[th0VarArr.length])));
        mf3Var.h = Thread.currentThread();
        Boolean bool = mf3Var.k;
        if (bool == null && (context2 = mf3Var.d) != null) {
            bool = Boolean.valueOf(hic.Q(context2));
            mf3Var.k = bool;
        }
        if (mf3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && mf3Var.i == null) {
            mf3Var.i = new fua(mf3Var.d, new cf3(mf3Var, (byte) 0), bool);
        }
        int i25 = kx4Var.a;
        f94[] f94VarArr2 = new f94[i25];
        mf3.c(kx4Var, mf3Var.g, f94VarArr2);
        mf3.a(kx4Var, mf3Var.g, f94VarArr2);
        mf3.b(kx4Var, mf3Var.g, f94VarArr2);
        hf3 hf3Var3 = mf3Var.g;
        Context context3 = mf3Var.d;
        int i26 = kx4Var.a;
        Pair e = mf3.e(f94VarArr2, i22);
        if (e == null) {
            int i27 = 0;
            while (true) {
                if (i27 >= i26) {
                    i7 = 2;
                    z3 = false;
                    break;
                } else if (2 == iArr15[i27] && s7cVarArr2[i27].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                } else {
                    i27++;
                }
            }
            i = i26;
            hf3Var = hf3Var3;
            i2 = i7;
            context = context3;
            iArr = iArr9;
            z2 = true;
            Pair l3 = mf3.l(1, kx4Var, iArr8, new ig(mf3Var, hf3Var, z3, iArr9, (byte) 3), new c23((byte) 7));
            if (l3 != null) {
                f94VarArr2[((Integer) l3.second).intValue()] = (f94) l3.first;
            }
            e = l3;
        } else {
            i = i26;
            hf3Var = hf3Var3;
            z2 = true;
            i2 = 2;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            f94 f94Var = (f94) e.first;
            str = f94Var.a.d[f94Var.b[0]].d;
        }
        Pair e2 = mf3.e(f94VarArr2, i2);
        Pair e3 = mf3.e(f94VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (hf3Var.w.a == i2) {
                int i28 = i;
                hf3Var2 = hf3Var;
                i3 = i28;
                f94VarArr = f94VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point y = (!hf3Var.k || context == null) ? null : hic.y(context);
                f94VarArr = f94VarArr2;
                int i29 = i;
                hf3Var2 = hf3Var;
                i3 = i29;
                str2 = str;
                l2 = mf3.l(i2, kx4Var, iArr8, new bu(hf3Var2, str, iArr, y, (byte) 11), new c23((byte) 6));
            }
            Pair l4 = ((hf3Var2.E || l2 == null) && hf3Var2.w.a != i2) ? mf3.l(4, kx4Var, iArr8, new ev2(hf3Var2, (byte) 20), new c23((byte) 5)) : null;
            if (l4 != null) {
                f94VarArr[((Integer) l4.second).intValue()] = (f94) l4.first;
            } else if (l2 != null) {
                f94VarArr[((Integer) l2.second).intValue()] = (f94) l2.first;
            }
        } else {
            int i30 = i;
            hf3Var2 = hf3Var;
            i3 = i30;
            f94VarArr = f94VarArr2;
            str2 = str;
        }
        if (mf3.e(f94VarArr, 3) == null) {
            if (hf3Var2.w.a == 2) {
                l = null;
            } else {
                if (!hf3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = hic.a;
                    str3 = locale.toLanguageTag();
                }
                l = mf3.l(3, kx4Var, iArr8, new cw2(hf3Var2, str2, str3, (byte) 5), new c23((byte) 8));
            }
            if (l != null) {
                f94VarArr[((Integer) l.second).intValue()] = (f94) l.first;
            }
        }
        int a2 = x07.a(0, 0, 0, 0);
        if (hf3Var2.w.a == 2) {
            iArr2 = iArr15;
            s7cVarArr = s7cVarArr2;
            iArr3 = iArr8;
        } else {
            int i31 = ws5.c;
            ?? cs5Var = new cs5(4);
            int i32 = 0;
            while (i32 < i25) {
                f94 f94Var2 = f94VarArr[i32];
                if (f94Var2 != null) {
                    r7c r7cVar = f94Var2.a;
                    if (!hf3Var2.E0.get(i32)) {
                        i5 = i32;
                        if (!hf3Var2.I.contains(Integer.valueOf(r7cVar.c))) {
                            cs5Var.f(r7cVar.b);
                            int i33 = 0;
                            while (true) {
                                int[] iArr16 = f94Var2.b;
                                iArr4 = iArr15;
                                if (i33 < iArr16.length) {
                                    String str5 = r7cVar.d[iArr16[i33]].n;
                                    if (str5 != null) {
                                        cs5Var.c(str5);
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
            ws5 g = cs5Var.g();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i34 = 0;
            while (i34 < i3) {
                if (iArr2[i34] != 5) {
                    i4 = i34;
                } else {
                    s7c s7cVar4 = s7cVarArr2[i34];
                    i4 = i34;
                    int i35 = 0;
                    while (i35 < s7cVar4.a) {
                        r7c a3 = s7cVar4.a(i35);
                        arrayList.add(a3);
                        s7c[] s7cVarArr3 = s7cVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i35].clone();
                        s7c s7cVar5 = s7cVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i36 = 0; i36 < iArr17.length; i36++) {
                            String str6 = a3.d[i36].n;
                            if (str6 != null && !g.contains(str6)) {
                                iArr17[i36] = a2;
                            }
                        }
                        arrayList2.add(iArr17);
                        i35++;
                        s7cVar4 = s7cVar5;
                        s7cVarArr2 = s7cVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i34 = i4 + 1;
                s7cVarArr2 = s7cVarArr2;
                iArr8 = iArr8;
            }
            s7cVarArr = s7cVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            r7c[] r7cVarArr2 = new r7c[size];
            v2f.p(arrayList.size() == size);
            arrayList.toArray(r7cVarArr2);
            s7c s7cVar6 = new s7c(r7cVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            v2f.p(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i37 = 0; i37 < i3; i37++) {
                if (iArr2[i37] == 5) {
                    f94 k = mf3.k(s7cVar6, iArr19, hf3Var2);
                    f94VarArr[i37] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[s7cVar6.b(k.a)], a2);
                }
            }
        }
        for (int i38 = 0; i38 < i3; i38++) {
            int i39 = iArr2[i38];
            if (i39 != 2 && i39 != 1 && i39 != 3 && i39 != 4 && i39 != 5 && f94VarArr[i38] == null) {
                f94VarArr[i38] = mf3.k(s7cVarArr[i38], iArr3[i38], hf3Var2);
            }
        }
        mf3.c(kx4Var, mf3Var.g, f94VarArr);
        mf3.a(kx4Var, mf3Var.g, f94VarArr);
        mf3.b(kx4Var, mf3Var.g, f94VarArr);
        wgf wgfVar = mf3Var.e;
        lc3 lc3Var2 = mf3Var.b;
        lc3Var2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (f94 f94Var3 : f94VarArr) {
            if (f94Var3 != null && f94Var3.b.length > 1) {
                hs5 p = ks5.p();
                p.c(new ma(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = f94VarArr.length;
        long[][] jArr = new long[length4];
        for (int i40 = 0; i40 < f94VarArr.length; i40++) {
            f94 f94Var4 = f94VarArr[i40];
            if (f94Var4 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr20 = f94Var4.b;
                jArr[i40] = new long[iArr20.length];
                for (int i41 = 0; i41 < iArr20.length; i41++) {
                    long j = f94Var4.a.d[iArr20[i41]].k;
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
        e3e.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(so7.b);
        ?? obj = new Object();
        e3e.b(2, "expectedValuesPerKey");
        hn7 hn7Var = new hn7(treeMap);
        hn7Var.h = obj;
        int i43 = 0;
        loop13: while (true) {
            if (i43 < length4) {
                long[] jArr5 = jArr[i43];
                if (jArr5.length <= 1) {
                    lc3Var = lc3Var2;
                    i6 = length4;
                    iArr5 = iArr21;
                } else {
                    int length5 = jArr5.length;
                    double[] dArr = new double[length5];
                    lc3Var = lc3Var2;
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
                        Map map = hn7Var.e;
                        Collection collection = (Collection) map.get(valueOf);
                        if (collection == null) {
                            Collection m = hn7Var.m();
                            if (m.add(valueOf2)) {
                                hn7Var.f++;
                                map.put(valueOf, m);
                            } else {
                                c37.c("New Collection violated the Collection spec");
                                f2 = null;
                                break loop13;
                            }
                        } else if (collection.add(valueOf2)) {
                            hn7Var.f++;
                        }
                        i46 = i47;
                        d2 = d4;
                    }
                    continue;
                }
                i43++;
                length4 = i6;
                iArr21 = iArr5;
                lc3Var2 = lc3Var;
            } else {
                lc3Var = lc3Var2;
                int[] iArr22 = iArr21;
                Collection collection2 = hn7Var.c;
                if (collection2 == null) {
                    collection2 = new q3(hn7Var, (byte) 1);
                    hn7Var.c = collection2;
                }
                ks5 q = ks5.q(collection2);
                for (int i48 = 0; i48 < q.size(); i48++) {
                    int intValue = ((Integer) q.get(i48)).intValue();
                    int i49 = iArr22[intValue] + 1;
                    iArr22[intValue] = i49;
                    jArr3[intValue] = jArr[intValue][i49];
                    na.v(arrayList3, jArr3);
                }
                for (int i50 = 0; i50 < f94VarArr.length; i50++) {
                    if (arrayList3.get(i50) != null) {
                        jArr3[i50] = jArr3[i50] << 1;
                    }
                }
                na.v(arrayList3, jArr3);
                hs5 p2 = ks5.p();
                for (int i51 = 0; i51 < arrayList3.size(); i51++) {
                    hs5 hs5Var = (hs5) arrayList3.get(i51);
                    if (hs5Var == null) {
                        f3 = te9.e;
                    } else {
                        f3 = hs5Var.f();
                    }
                    p2.c(f3);
                }
                f2 = p2.f();
            }
        }
        g94[] g94VarArr2 = new g94[f94VarArr.length];
        for (int i52 = 0; i52 < f94VarArr.length; i52++) {
            f94 f94Var5 = f94VarArr[i52];
            if (f94Var5 != null) {
                int[] iArr23 = f94Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    r7c r7cVar2 = f94Var5.a;
                    if (length6 == 1) {
                        naVar = new uh0(0, r7cVar2, new int[]{iArr23[0]});
                    } else {
                        naVar = new na(r7cVar2, iArr23, lc3Var, 10000L, 25000L, 25000L, (ks5) f2.get(i52));
                    }
                    g94VarArr2[i52] = naVar;
                }
            }
        }
        ag9[] ag9VarArr = new ag9[i25];
        for (int i53 = 0; i53 < i25; i53++) {
            ag9VarArr[i53] = (mf3Var.g.E0.get(i53) || mf3Var.g.I.contains(Integer.valueOf(((int[]) kx4Var.b)[i53])) || (((int[]) kx4Var.b)[i53] != -2 && g94VarArr2[i53] == null)) ? null : ag9.c;
        }
        mf3Var.g.getClass();
        hf3 hf3Var4 = mf3Var.g;
        if (hf3Var4.w.a != 0) {
            int i54 = 0;
            int i55 = 0;
            int i56 = -1;
            while (true) {
                if (i54 < kx4Var.a) {
                    int i57 = ((int[]) kx4Var.b)[i54];
                    g94 g94Var = g94VarArr2[i54];
                    if (i57 != 1) {
                        if (g94Var != null) {
                            break;
                        }
                    } else if (g94Var != null && g94Var.length() == 1) {
                        if (mf3.j(hf3Var4, iArr3[i54][((s7c[]) kx4Var.c)[i54].b(g94Var.c())][g94Var.j(0)], g94Var.n())) {
                            i55++;
                            i56 = i54;
                        }
                    }
                    i54++;
                } else if (i55 == 1) {
                    int i58 = hf3Var4.w.b ? 1 : 2;
                    ag9 ag9Var = ag9VarArr[i56];
                    ag9VarArr[i56] = new ag9(i58, ag9Var != null && ag9Var.b);
                }
            }
        }
        Pair create = Pair.create(ag9VarArr, g94VarArr2);
        g94[] g94VarArr3 = (g94[]) create.second;
        int length7 = g94VarArr3.length;
        List[] listArr = new List[length7];
        for (int i59 = 0; i59 < g94VarArr3.length; i59++) {
            g94 g94Var2 = g94VarArr3[i59];
            if (g94Var2 != null) {
                te9Var = ks5.u(g94Var2);
            } else {
                is5 is5Var = ks5.b;
                te9Var = te9.e;
            }
            listArr[i59] = te9Var;
        }
        ?? cs5Var2 = new cs5(4);
        int i60 = 0;
        while (true) {
            int i61 = kx4Var.a;
            s7c[] s7cVarArr4 = (s7c[]) kx4Var.c;
            if (i60 >= i61) {
                break;
            }
            s7c s7cVar7 = s7cVarArr4[i60];
            int i62 = 0;
            while (i62 < s7cVar7.a) {
                r7c a4 = s7cVar7.a(i62);
                int i63 = s7cVarArr4[i60].a(i62).a;
                int[] iArr24 = new int[i63];
                int i64 = 0;
                int i65 = 0;
                while (i65 < i63) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) kx4Var.e)[i60][i62][i65] & 7) == 4) {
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
                    String str8 = s7cVarArr4[i67].a(i62).d[copyOf[i68]].t;
                    int i70 = i69 + 1;
                    if (i69 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i66 = Math.min(i66, ((int[][][]) kx4Var.e)[i67][i62][i68] & 24);
                    i68++;
                    i69 = i70;
                    copyOf = iArr25;
                }
                if (z4) {
                    i66 = Math.min(i66, ((int[]) kx4Var.d)[i67]);
                }
                boolean z5 = i66 != 0;
                int i71 = a4.a;
                int[] iArr26 = new int[i71];
                boolean[] zArr = new boolean[i71];
                int i72 = 0;
                while (i72 < a4.a) {
                    iArr26[i72] = ((int[][][]) kx4Var.e)[i67][i62][i72] & 7;
                    int i73 = 0;
                    boolean z6 = false;
                    while (i73 < length7) {
                        List list = listArr3[i73];
                        int i74 = length7;
                        s7c s7cVar8 = s7cVar7;
                        int i75 = 0;
                        while (true) {
                            if (i75 < list.size()) {
                                g94 g94Var3 = (g94) list.get(i75);
                                int i76 = i75;
                                if (g94Var3.c().equals(a4) && g94Var3.u(i72) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i75 = i76 + 1;
                            }
                        }
                        i73++;
                        length7 = i74;
                        s7cVar7 = s7cVar8;
                    }
                    zArr[i72] = z6;
                    i72++;
                    s7cVar7 = s7cVar7;
                }
                cs5Var2.c(new c8c(a4, z5, iArr26, zArr));
                i62++;
                listArr = listArr3;
                i60 = i67;
                length7 = length7;
                s7cVar7 = s7cVar7;
            }
            i60++;
        }
        s7c s7cVar9 = (s7c) kx4Var.f;
        for (int i77 = 0; i77 < s7cVar9.a; i77++) {
            r7c a5 = s7cVar9.a(i77);
            int[] iArr27 = new int[a5.a];
            Arrays.fill(iArr27, 0);
            cs5Var2.c(new c8c(a5, false, iArr27, new boolean[a5.a]));
        }
        b8c b8cVar = new b8c((ag9[]) create.first, (g94[]) create.second, new d8c(cs5Var2.f()), kx4Var);
        for (int i78 = 0; i78 < b8cVar.b; i78++) {
            boolean q2 = b8cVar.q(i78);
            g94[] g94VarArr4 = (g94[]) b8cVar.d;
            if (q2) {
                v2f.p(g94VarArr4[i78] != null || this.j[i78].b == -2);
            } else {
                v2f.p(g94VarArr4[i78] == null);
            }
        }
        for (g94 g94Var4 : (g94[]) b8cVar.d) {
            if (g94Var4 != null) {
                g94Var4.q(f);
                g94Var4.h(z);
            }
        }
        return b8cVar;
    }
}
