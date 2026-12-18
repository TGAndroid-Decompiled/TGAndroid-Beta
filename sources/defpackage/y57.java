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
import java.util.TreeMap;
public final class y57 {
    public final yx6 a;
    public final Object b;
    public final o9a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public z57 g;
    public final boolean[] h;
    public final boolean[] i;
    public final qi0[] j;
    public final fi3 k;
    public final fc7 l;
    public y57 m;
    public okc n;
    public sw6 o;
    public long p;

    public y57(qi0[] qi0VarArr, long j, fi3 fi3Var, re3 re3Var, fc7 fc7Var, z57 z57Var, sw6 sw6Var) {
        this.j = qi0VarArr;
        this.p = j;
        this.k = fi3Var;
        this.l = fc7Var;
        sb7 sb7Var = z57Var.a;
        Object obj = sb7Var.a;
        this.b = obj;
        this.g = z57Var;
        this.n = okc.d;
        this.o = sw6Var;
        this.c = new o9a[qi0VarArr.length];
        this.h = new boolean[qi0VarArr.length];
        this.i = new boolean[qi0VarArr.length];
        long j2 = z57Var.b;
        fc7Var.getClass();
        int i = fw8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        sb7 a = sb7Var.a(pair.second);
        ec7 ec7Var = (ec7) fc7Var.e.get(obj2);
        ec7Var.getClass();
        fc7Var.h.add(ec7Var);
        dc7 dc7Var = (dc7) fc7Var.g.get(ec7Var);
        if (dc7Var != null) {
            dc7Var.a.f(dc7Var.b);
        }
        ec7Var.c.add(a);
        yx6 c = ec7Var.a.c(a, re3Var, j2);
        fc7Var.d.put(c, ec7Var);
        fc7Var.c();
        this.a = c;
    }

    public final long a(sw6 sw6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        qi0[] qi0VarArr;
        boolean[] zArr3;
        o9a[] o9aVarArr;
        boolean z2;
        id4[] id4VarArr = (id4[]) sw6Var.d;
        int i = 0;
        while (true) {
            int i2 = sw6Var.b;
            zArr2 = this.i;
            boolean z3 = true;
            if (i >= i2) {
                break;
            }
            if (z || !sw6Var.q(this.o, i)) {
                z3 = false;
            }
            zArr2[i] = z3;
            i++;
        }
        int i3 = 0;
        while (true) {
            qi0VarArr = this.j;
            int length = qi0VarArr.length;
            zArr3 = zArr2;
            o9aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (qi0VarArr[i3].b == -2) {
                o9aVarArr[i3] = 0;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = sw6Var;
        c();
        long e = this.a.e(id4VarArr, zArr3, o9aVarArr, zArr, j);
        for (int i4 = 0; i4 < qi0VarArr.length; i4++) {
            if (qi0VarArr[i4].b == -2 && this.o.r(i4)) {
                o9aVarArr[i4] = new Object();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < o9aVarArr.length; i5++) {
            if (o9aVarArr[i5] != 0) {
                nif.q(sw6Var.r(i5));
                if (qi0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                if (id4VarArr[i5] == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                nif.q(z2);
            }
        }
        return e;
    }

    public final void b() {
        if (this.m == null) {
            int i = 0;
            while (true) {
                sw6 sw6Var = this.o;
                if (i < sw6Var.b) {
                    boolean r = sw6Var.r(i);
                    id4 id4Var = ((id4[]) this.o.d)[i];
                    if (r && id4Var != null) {
                        id4Var.l();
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
                sw6 sw6Var = this.o;
                if (i < sw6Var.b) {
                    boolean r = sw6Var.r(i);
                    id4 id4Var = ((id4[]) this.o.d)[i];
                    if (r && id4Var != null) {
                        id4Var.enable();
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
            j = this.a.v();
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

    public final void f(float f, uac uacVar, boolean z) {
        this.e = true;
        this.n = this.a.t();
        sw6 j = j(f, uacVar, z);
        z57 z57Var = this.g;
        long j2 = z57Var.b;
        long j3 = z57Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        z57 z57Var2 = this.g;
        this.p = (z57Var2.b - a) + j4;
        this.g = z57Var2.b(a, z57Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            if (!this.f || this.a.v() == Long.MIN_VALUE) {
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
        fc7 fc7Var = this.l;
        yx6 yx6Var = this.a;
        try {
            IdentityHashMap identityHashMap = fc7Var.d;
            ec7 ec7Var = (ec7) identityHashMap.remove(yx6Var);
            ec7Var.getClass();
            ec7Var.a.o(yx6Var);
            ec7Var.c.remove(yx6Var.a);
            if (!identityHashMap.isEmpty()) {
                fc7Var.c();
            }
            fc7Var.d(ec7Var);
        } catch (RuntimeException e) {
            v0e.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final sw6 j(float f, uac uacVar, boolean z) {
        int i;
        ai3 ai3Var;
        int i2;
        boolean z2;
        int[] iArr;
        Context context;
        String str;
        ai3 ai3Var2;
        int i3;
        hd4[] hd4VarArr;
        String str2;
        int[] iArr2;
        okc[] okcVarArr;
        int[][][] iArr3;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int[] iArr4;
        id4[] id4VarArr;
        boolean z5;
        boolean z6;
        boolean z7;
        hp9 hp9Var;
        int i6;
        boolean z8;
        oq9 oq9Var;
        ri0 qaVar;
        hp9 g;
        int i7;
        int[] iArr5;
        long[][] jArr;
        double d;
        long j;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Point point;
        Pair l2;
        Pair l3;
        int i8;
        boolean z9;
        Context context2;
        int i9;
        int[] iArr6;
        int i10;
        fi3 fi3Var = this.k;
        qi0[] qi0VarArr = this.j;
        okc okcVar = this.n;
        fi3Var.getClass();
        int i11 = 1;
        int[] iArr7 = new int[qi0VarArr.length + 1];
        int length = qi0VarArr.length + 1;
        nkc[][] nkcVarArr = new nkc[length];
        int[][][] iArr8 = new int[qi0VarArr.length + 1][];
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = okcVar.a;
            nkcVarArr[i12] = new nkc[i13];
            iArr8[i12] = new int[i13];
        }
        int length2 = qi0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i14 = 0; i14 < length2; i14++) {
            iArr9[i14] = qi0VarArr[i14].H();
        }
        int i15 = 0;
        while (i15 < okcVar.a) {
            nkc a = okcVar.a(i15);
            if (a.c == 5) {
                i9 = i11;
            } else {
                i9 = 0;
            }
            int length3 = qi0VarArr.length;
            int i16 = i11;
            int i17 = 0;
            int i18 = 0;
            while (i18 < qi0VarArr.length) {
                qi0 qi0Var = qi0VarArr[i18];
                okc okcVar2 = okcVar;
                int[] iArr10 = iArr7;
                int i19 = i11;
                int i20 = 0;
                for (int i21 = 0; i21 < a.a; i21++) {
                    i20 = Math.max(i20, qi0Var.G(a.d[i21]) & 7);
                }
                if (iArr10[i18] == 0) {
                    i10 = i19;
                } else {
                    i10 = 0;
                }
                if (i20 > i17 || (i20 == i17 && i9 != 0 && i16 == 0 && i10 != 0)) {
                    i17 = i20;
                    i16 = i10;
                    length3 = i18;
                }
                i18++;
                okcVar = okcVar2;
                iArr7 = iArr10;
                i11 = i19;
            }
            okc okcVar3 = okcVar;
            int[] iArr11 = iArr7;
            int i22 = i11;
            if (length3 == qi0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                qi0 qi0Var2 = qi0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i23 = 0; i23 < a.a; i23++) {
                    iArr12[i23] = qi0Var2.G(a.d[i23]);
                }
                iArr6 = iArr12;
            }
            int i24 = iArr11[length3];
            nkcVarArr[length3][i24] = a;
            iArr8[length3][i24] = iArr6;
            iArr11[length3] = i24 + 1;
            i15++;
            okcVar = okcVar3;
            iArr7 = iArr11;
            i11 = i22;
        }
        int[] iArr13 = iArr7;
        int i25 = i11;
        okc[] okcVarArr2 = new okc[qi0VarArr.length];
        String[] strArr = new String[qi0VarArr.length];
        int[] iArr14 = new int[qi0VarArr.length];
        for (int i26 = 0; i26 < qi0VarArr.length; i26++) {
            int i27 = iArr13[i26];
            okcVarArr2[i26] = new okc((nkc[]) ovc.Z(i27, nkcVarArr[i26]));
            iArr8[i26] = (int[][]) ovc.Z(i27, iArr8[i26]);
            strArr[i26] = qi0VarArr[i26].i();
            iArr14[i26] = qi0VarArr[i26].b;
        }
        int[] iArr15 = iArr14;
        u25 u25Var = new u25(iArr15, okcVarArr2, iArr9, iArr8, new okc((nkc[]) ovc.Z(iArr13[qi0VarArr.length], nkcVarArr[qi0VarArr.length])));
        fi3Var.h = Thread.currentThread();
        Boolean bool = fi3Var.k;
        if (bool == null && (context2 = fi3Var.d) != null) {
            bool = Boolean.valueOf(ovc.T(context2));
            fi3Var.k = bool;
        }
        if (fi3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && fi3Var.i == null) {
            fi3Var.i = new b6b(fi3Var.d, new og2(fi3Var, (byte) 29), bool);
        }
        int i28 = u25Var.a;
        hd4[] hd4VarArr2 = new hd4[i28];
        fi3.c(u25Var, fi3Var.g, hd4VarArr2);
        fi3.a(u25Var, fi3Var.g, hd4VarArr2);
        fi3.b(u25Var, fi3Var.g, hd4VarArr2);
        ai3 ai3Var3 = fi3Var.g;
        Context context3 = fi3Var.d;
        int i29 = u25Var.a;
        Pair e = fi3.e(hd4VarArr2, i25);
        if (e == null) {
            int i30 = 0;
            while (true) {
                if (i30 < i29) {
                    if (2 == iArr15[i30] && okcVarArr2[i30].a > 0) {
                        i8 = 2;
                        z9 = true;
                        break;
                    }
                    i30++;
                } else {
                    i8 = 2;
                    z9 = false;
                    break;
                }
            }
            i = i29;
            ai3Var = ai3Var3;
            i2 = i8;
            context = context3;
            vg vgVar = new vg(fi3Var, ai3Var, z9, iArr9, (byte) 3);
            z2 = true;
            iArr = iArr9;
            e = fi3.l(1, u25Var, iArr8, vgVar, new a43((byte) 7));
            if (e != null) {
                hd4VarArr2[((Integer) e.second).intValue()] = (hd4) e.first;
            }
        } else {
            i = i29;
            ai3Var = ai3Var3;
            i2 = 2;
            z2 = true;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            hd4 hd4Var = (hd4) e.first;
            str = hd4Var.a.d[hd4Var.b[0]].d;
        }
        Pair e2 = fi3.e(hd4VarArr2, i2);
        Pair e3 = fi3.e(hd4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (ai3Var.w.a == i2) {
                int i31 = i;
                ai3Var2 = ai3Var;
                i3 = i31;
                hd4VarArr = hd4VarArr2;
                str2 = str;
                l2 = null;
            } else {
                if (ai3Var.k && context != null) {
                    point = ovc.A(context);
                } else {
                    point = null;
                }
                hd4VarArr = hd4VarArr2;
                int i32 = i;
                ai3Var2 = ai3Var;
                i3 = i32;
                str2 = str;
                l2 = fi3.l(i2, u25Var, iArr8, new ou(ai3Var2, str, iArr, point, (byte) 11), new a43((byte) 6));
            }
            if ((!ai3Var2.E && l2 != null) || ai3Var2.w.a == i2) {
                l3 = null;
            } else {
                l3 = fi3.l(4, u25Var, iArr8, new vh3(ai3Var2), new a43((byte) 5));
            }
            if (l3 != null) {
                hd4VarArr[((Integer) l3.second).intValue()] = (hd4) l3.first;
            } else if (l2 != null) {
                hd4VarArr[((Integer) l2.second).intValue()] = (hd4) l2.first;
            }
        } else {
            int i33 = i;
            ai3Var2 = ai3Var;
            i3 = i33;
            hd4VarArr = hd4VarArr2;
            str2 = str;
        }
        if (fi3.e(hd4VarArr, 3) == null) {
            if (ai3Var2.w.a == 2) {
                l = null;
            } else {
                if (ai3Var2.B && context != null && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled() && (locale = captioningManager.getLocale()) != null) {
                    String str4 = ovc.a;
                    str3 = locale.toLanguageTag();
                } else {
                    str3 = null;
                }
                l = fi3.l(3, u25Var, iArr8, new by2(ai3Var2, str2, str3, (byte) 5), new a43((byte) 8));
            }
            if (l != null) {
                hd4VarArr[((Integer) l.second).intValue()] = (hd4) l.first;
            }
        }
        int c = le9.c(0, 0, 0, 0);
        if (ai3Var2.w.a == 2) {
            iArr2 = iArr15;
            okcVarArr = okcVarArr2;
            iArr3 = iArr8;
        } else {
            int i34 = g06.c;
            ?? nz5Var = new nz5(4);
            int i35 = 0;
            while (i35 < i28) {
                hd4 hd4Var2 = hd4VarArr[i35];
                if (hd4Var2 != null) {
                    nkc nkcVar = hd4Var2.a;
                    if (!ai3Var2.E0.get(i35)) {
                        i5 = i35;
                        if (!ai3Var2.I.contains(Integer.valueOf(nkcVar.c))) {
                            nz5Var.f(nkcVar.b);
                            int i36 = 0;
                            while (true) {
                                int[] iArr16 = hd4Var2.b;
                                iArr4 = iArr15;
                                if (i36 < iArr16.length) {
                                    String str5 = nkcVar.d[iArr16[i36]].n;
                                    if (str5 != null) {
                                        nz5Var.c(str5);
                                    }
                                    i36++;
                                    iArr15 = iArr4;
                                }
                            }
                            i35 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i35 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i35;
                iArr4 = iArr15;
                i35 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            g06 h = nz5Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i37 = 0;
            while (i37 < i3) {
                if (iArr2[i37] != 5) {
                    i4 = i37;
                } else {
                    okc okcVar4 = okcVarArr2[i37];
                    i4 = i37;
                    int i38 = 0;
                    while (i38 < okcVar4.a) {
                        nkc a2 = okcVar4.a(i38);
                        arrayList.add(a2);
                        okc[] okcVarArr3 = okcVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i38].clone();
                        okc okcVar5 = okcVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i39 = 0; i39 < iArr17.length; i39++) {
                            String str6 = a2.d[i39].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i39] = c;
                            }
                        }
                        arrayList2.add(iArr17);
                        i38++;
                        okcVar4 = okcVar5;
                        okcVarArr2 = okcVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i37 = i4 + 1;
                okcVarArr2 = okcVarArr2;
                iArr8 = iArr8;
            }
            okcVarArr = okcVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            nkc[] nkcVarArr2 = new nkc[size];
            if (arrayList.size() == size) {
                z3 = true;
            } else {
                z3 = false;
            }
            nif.q(z3);
            arrayList.toArray(nkcVarArr2);
            okc okcVar6 = new okc(nkcVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2];
            if (arrayList2.size() == size2) {
                z4 = true;
            } else {
                z4 = false;
            }
            nif.q(z4);
            arrayList2.toArray(iArr19);
            for (int i40 = 0; i40 < i3; i40++) {
                if (iArr2[i40] == 5) {
                    hd4 k = fi3.k(okcVar6, iArr19, ai3Var2);
                    hd4VarArr[i40] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[okcVar6.b(k.a)], c);
                }
            }
        }
        for (int i41 = 0; i41 < i3; i41++) {
            int i42 = iArr2[i41];
            if (i42 != 2 && i42 != 1 && i42 != 3 && i42 != 4 && i42 != 5 && hd4VarArr[i41] == null) {
                hd4VarArr[i41] = fi3.k(okcVarArr[i41], iArr3[i41], ai3Var2);
            }
        }
        fi3.c(u25Var, fi3Var.g, hd4VarArr);
        fi3.a(u25Var, fi3Var.g, hd4VarArr);
        fi3.b(u25Var, fi3Var.g, hd4VarArr);
        c5g c5gVar = fi3Var.e;
        ve3 ve3Var = fi3Var.b;
        ve3Var.getClass();
        c5gVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (hd4 hd4Var3 : hd4VarArr) {
            if (hd4Var3 != null && hd4Var3.b.length > 1) {
                sz5 p = uz5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            } else {
                arrayList3.add(null);
            }
        }
        int length4 = hd4VarArr.length;
        long[][] jArr2 = new long[length4];
        for (int i43 = 0; i43 < hd4VarArr.length; i43++) {
            hd4 hd4Var4 = hd4VarArr[i43];
            if (hd4Var4 == null) {
                jArr2[i43] = new long[0];
            } else {
                int[] iArr20 = hd4Var4.b;
                jArr2[i43] = new long[iArr20.length];
                for (int i44 = 0; i44 < iArr20.length; i44++) {
                    long j2 = hd4Var4.a.d[iArr20[i44]].k;
                    long[] jArr3 = jArr2[i43];
                    if (j2 == -1) {
                        j2 = 0;
                    }
                    jArr3[i44] = j2;
                }
                Arrays.sort(jArr2[i43]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i45 = 0; i45 < length4; i45++) {
            long[] jArr5 = jArr2[i45];
            if (jArr5.length == 0) {
                j = 0;
            } else {
                j = jArr5[0];
            }
            jArr4[i45] = j;
        }
        qa.v(arrayList3, jArr4);
        sje.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(jx7.b);
        ?? obj = new Object();
        sje.b(2, "expectedValuesPerKey");
        ?? z2Var = new z2(treeMap);
        z2Var.h = obj;
        int i46 = 0;
        while (i46 < length4) {
            long[] jArr6 = jArr2[i46];
            if (jArr6.length <= 1) {
                i7 = length4;
                iArr5 = iArr21;
                jArr = jArr2;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                i7 = length4;
                int i47 = 0;
                while (true) {
                    long[] jArr7 = jArr2[i46];
                    iArr5 = iArr21;
                    double d2 = 0.0d;
                    jArr = jArr2;
                    if (i47 >= jArr7.length) {
                        break;
                    }
                    long j3 = jArr7[i47];
                    if (j3 != -1) {
                        d2 = Math.log(j3);
                    }
                    dArr[i47] = d2;
                    i47++;
                    iArr21 = iArr5;
                    jArr2 = jArr;
                }
                int i48 = length5 - 1;
                double d3 = dArr[i48] - dArr[0];
                int i49 = 0;
                while (i49 < i48) {
                    double d4 = dArr[i49];
                    int i50 = i49 + 1;
                    double d5 = (d4 + dArr[i50]) * 0.5d;
                    if (d3 == 0.0d) {
                        d = 1.0d;
                    } else {
                        d = (d5 - dArr[0]) / d3;
                    }
                    z2Var.n(Double.valueOf(d), Integer.valueOf(i46));
                    i49 = i50;
                }
            }
            i46++;
            length4 = i7;
            iArr21 = iArr5;
            jArr2 = jArr;
        }
        int[] iArr22 = iArr21;
        long[][] jArr8 = jArr2;
        Collection collection = z2Var.c;
        if (collection == null) {
            collection = new q3((Object) z2Var, (byte) 1);
            z2Var.c = collection;
        }
        uz5 q = uz5.q(collection);
        for (int i51 = 0; i51 < q.size(); i51++) {
            int intValue = ((Integer) q.get(i51)).intValue();
            int i52 = iArr22[intValue] + 1;
            iArr22[intValue] = i52;
            jArr4[intValue] = jArr8[intValue][i52];
            qa.v(arrayList3, jArr4);
        }
        for (int i53 = 0; i53 < hd4VarArr.length; i53++) {
            if (arrayList3.get(i53) != null) {
                jArr4[i53] = jArr4[i53] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        sz5 p2 = uz5.p();
        for (int i54 = 0; i54 < arrayList3.size(); i54++) {
            sz5 sz5Var = (sz5) arrayList3.get(i54);
            if (sz5Var == null) {
                g = hp9.e;
            } else {
                g = sz5Var.g();
            }
            p2.c(g);
        }
        hp9 g2 = p2.g();
        id4[] id4VarArr2 = new id4[hd4VarArr.length];
        for (int i55 = 0; i55 < hd4VarArr.length; i55++) {
            hd4 hd4Var5 = hd4VarArr[i55];
            if (hd4Var5 != null) {
                int[] iArr23 = hd4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    nkc nkcVar2 = hd4Var5.a;
                    if (length6 == 1) {
                        qaVar = new ri0(0, nkcVar2, new int[]{iArr23[0]});
                    } else {
                        qaVar = new qa(nkcVar2, iArr23, ve3Var, (uz5) g2.get(i55));
                    }
                    id4VarArr2[i55] = qaVar;
                }
            }
        }
        oq9[] oq9VarArr = new oq9[i28];
        for (int i56 = 0; i56 < i28; i56++) {
            int i57 = ((int[]) u25Var.b)[i56];
            if (!fi3Var.g.E0.get(i56) && !fi3Var.g.I.contains(Integer.valueOf(i57)) && (((int[]) u25Var.b)[i56] == -2 || id4VarArr2[i56] != null)) {
                oq9Var = oq9.c;
            } else {
                oq9Var = null;
            }
            oq9VarArr[i56] = oq9Var;
        }
        fi3Var.g.getClass();
        ai3 ai3Var4 = fi3Var.g;
        if (ai3Var4.w.a != 0) {
            int i58 = 0;
            int i59 = 0;
            int i60 = -1;
            while (true) {
                if (i58 < u25Var.a) {
                    int i61 = ((int[]) u25Var.b)[i58];
                    id4 id4Var = id4VarArr2[i58];
                    if (i61 != 1) {
                        if (id4Var != null) {
                            break;
                        }
                    } else if (id4Var != null && id4Var.length() == 1) {
                        if (fi3.j(ai3Var4, iArr3[i58][((okc[]) u25Var.c)[i58].b(id4Var.c())][id4Var.j(0)], id4Var.n())) {
                            i59++;
                            i60 = i58;
                        }
                    }
                    i58++;
                } else if (i59 == 1) {
                    if (ai3Var4.w.b) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    oq9 oq9Var2 = oq9VarArr[i60];
                    if (oq9Var2 != null && oq9Var2.b) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    oq9VarArr[i60] = new oq9(i6, z8);
                }
            }
        }
        Pair create = Pair.create(oq9VarArr, id4VarArr2);
        id4[] id4VarArr3 = (id4[]) create.second;
        int length7 = id4VarArr3.length;
        List[] listArr = new List[length7];
        for (int i62 = 0; i62 < id4VarArr3.length; i62++) {
            id4 id4Var2 = id4VarArr3[i62];
            if (id4Var2 != null) {
                hp9Var = uz5.u(id4Var2);
            } else {
                xu4 xu4Var = uz5.b;
                hp9Var = hp9.e;
            }
            listArr[i62] = hp9Var;
        }
        ?? nz5Var2 = new nz5(4);
        int i63 = 0;
        while (true) {
            int i64 = u25Var.a;
            okc[] okcVarArr4 = (okc[]) u25Var.c;
            if (i63 >= i64) {
                break;
            }
            okc okcVar7 = okcVarArr4[i63];
            int i65 = 0;
            while (i65 < okcVar7.a) {
                nkc a3 = okcVar7.a(i65);
                int i66 = okcVarArr4[i63].a(i65).a;
                int[] iArr24 = new int[i66];
                int i67 = 0;
                int i68 = 0;
                while (i68 < i66) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) u25Var.e)[i63][i65][i68] & 7) == 4) {
                        iArr24[i67] = i68;
                        i67++;
                    }
                    i68++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i67);
                int i69 = 16;
                int i70 = i63;
                String str7 = null;
                int i71 = 0;
                boolean z10 = false;
                int i72 = 0;
                while (i71 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = okcVarArr4[i70].a(i65).d[copyOf[i71]].t;
                    int i73 = i72 + 1;
                    if (i72 == 0) {
                        str7 = str8;
                    } else {
                        z10 |= !Objects.equals(str7, str8);
                    }
                    i69 = Math.min(i69, ((int[][][]) u25Var.e)[i70][i65][i71] & 24);
                    i71++;
                    i72 = i73;
                    copyOf = iArr25;
                }
                if (z10) {
                    i69 = Math.min(i69, ((int[]) u25Var.d)[i70]);
                }
                if (i69 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                int i74 = a3.a;
                int[] iArr26 = new int[i74];
                boolean[] zArr = new boolean[i74];
                int i75 = 0;
                while (i75 < a3.a) {
                    iArr26[i75] = ((int[][][]) u25Var.e)[i70][i65][i75] & 7;
                    int i76 = 0;
                    boolean z11 = false;
                    while (i76 < length7) {
                        List list = listArr3[i76];
                        int i77 = length7;
                        okc okcVar8 = okcVar7;
                        int i78 = 0;
                        while (true) {
                            if (i78 < list.size()) {
                                id4 id4Var3 = (id4) list.get(i78);
                                int i79 = i78;
                                if (id4Var3.c().equals(a3) && id4Var3.u(i75) != -1) {
                                    z11 = true;
                                    break;
                                }
                                i78 = i79 + 1;
                            }
                        }
                        i76++;
                        length7 = i77;
                        okcVar7 = okcVar8;
                    }
                    zArr[i75] = z11;
                    i75++;
                    okcVar7 = okcVar7;
                }
                nz5Var2.c(new xkc(a3, z7, iArr26, zArr));
                i65++;
                listArr = listArr3;
                i63 = i70;
                length7 = length7;
                okcVar7 = okcVar7;
            }
            i63++;
        }
        okc okcVar9 = (okc) u25Var.f;
        for (int i80 = 0; i80 < okcVar9.a; i80++) {
            nkc a4 = okcVar9.a(i80);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            nz5Var2.c(new xkc(a4, false, iArr27, new boolean[a4.a]));
        }
        sw6 sw6Var = new sw6((oq9[]) create.first, (id4[]) create.second, new ykc(nz5Var2.g()), u25Var);
        for (int i81 = 0; i81 < sw6Var.b; i81++) {
            boolean r = sw6Var.r(i81);
            id4[] id4VarArr4 = (id4[]) sw6Var.d;
            if (r) {
                if (id4VarArr4[i81] == null && this.j[i81].b != -2) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                nif.q(z6);
            } else {
                if (id4VarArr4[i81] == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                nif.q(z5);
            }
        }
        for (id4 id4Var4 : (id4[]) sw6Var.d) {
            if (id4Var4 != null) {
                id4Var4.q(f);
                id4Var4.h(z);
            }
        }
        return sw6Var;
    }
}
