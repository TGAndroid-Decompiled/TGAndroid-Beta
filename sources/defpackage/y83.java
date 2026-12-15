package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class y83 implements f07, kha {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kq F;
    public final mu3 G;
    public e07 H;
    public ut2 K;
    public u83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final vj2 b;
    public final fdc c;
    public final pu3 d;
    public final cif e;
    public final cia f;
    public final long h;
    public final mh6 n;
    public final y37 r;
    public final ecc s;
    public final x83[] w;
    public final kn7 x;
    public final dp8 y;
    public boolean O = true;
    public gk2[] I = new gk2[0];
    public g84[] J = new g84[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public y83(int i, u83 u83Var, cia ciaVar, int i2, vj2 vj2Var, fdc fdcVar, pu3 pu3Var, mu3 mu3Var, cif cifVar, kq kqVar, long j, mh6 mh6Var, y37 y37Var, kn7 kn7Var, bw9 bw9Var, fp8 fp8Var) {
        String j2;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        is4[][] is4VarArr;
        is4[] is4VarArr2;
        oh3 i4;
        Integer num;
        vj2 vj2Var2 = vj2Var;
        pu3 pu3Var2 = pu3Var;
        this.a = i;
        this.L = u83Var;
        this.f = ciaVar;
        this.M = i2;
        this.b = vj2Var2;
        this.c = fdcVar;
        this.d = pu3Var2;
        this.G = mu3Var;
        this.e = cifVar;
        this.F = kqVar;
        this.h = j;
        this.n = mh6Var;
        this.r = y37Var;
        this.x = kn7Var;
        boolean z = true;
        this.y = new dp8(u83Var, bw9Var, y37Var);
        int i5 = 0;
        kn7Var.getClass();
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        this.K = new ut2(li9Var, li9Var);
        of8 b = u83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(i4f.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            hashMap.put(Long.valueOf(((ia) list2.get(i6)).a), Integer.valueOf(i6));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        int i7 = 0;
        while (i7 < size) {
            ia iaVar = (ia) list2.get(i7);
            List list3 = iaVar.e;
            List list4 = iaVar.f;
            boolean z2 = z;
            oh3 i8 = i("http://dashif.org/guidelines/trickmode", list3);
            i8 = i8 == null ? i("http://dashif.org/guidelines/trickmode", list4) : i8;
            int intValue = (i8 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(i8.b)))) == null || !b(iaVar, (ia) list2.get(num.intValue()))) ? i7 : num.intValue();
            if (intValue == i7 && (i4 = i("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = i4.b;
                String str2 = smc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i9 = i5; i9 < length; i9++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i9])));
                    if (num2 != null && b(iaVar, (ia) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i7) {
                List list5 = (List) sparseArray.get(i7);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i7, list6);
                arrayList.remove(list5);
            }
            i7++;
            z = z2;
            i5 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2];
        for (int i10 = 0; i10 < size2; i10++) {
            int[] e = j1f.e((Collection) arrayList.get(i10));
            iArr2[i10] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        is4[][] is4VarArr3 = new is4[size2];
        int i11 = 0;
        int i12 = 0;
        while (i11 < size2) {
            int[] iArr3 = iArr2[i11];
            int length2 = iArr3.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((ia) list2.get(iArr3[i13])).c;
                iArr = iArr2;
                for (int i14 = 0; i14 < list7.size(); i14++) {
                    if (!((yk9) list7.get(i14)).d.isEmpty()) {
                        zArr2[i11] = z3;
                        i12++;
                        break;
                    }
                }
                i13++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i11];
            int length3 = iArr4.length;
            int i15 = 0;
            while (true) {
                if (i15 < length3) {
                    int i16 = iArr4[i15];
                    ia iaVar2 = (ia) list2.get(i16);
                    List list8 = ((ia) list2.get(i16)).d;
                    int[] iArr5 = iArr4;
                    int i17 = 0;
                    while (i17 < list8.size()) {
                        oh3 oh3Var = (oh3) list8.get(i17);
                        zArr = zArr2;
                        is4VarArr = is4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(oh3Var.a)) {
                            hs4 hs4Var = new hs4();
                            hs4Var.s = wm7.n("application/cea-608");
                            hs4Var.a = g37.p(new StringBuilder(), iaVar2.a, ":cea608");
                            is4VarArr2 = o(oh3Var, T, new is4(hs4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(oh3Var.a)) {
                            hs4 hs4Var2 = new hs4();
                            hs4Var2.s = wm7.n("application/cea-708");
                            hs4Var2.a = g37.p(new StringBuilder(), iaVar2.a, ":cea708");
                            is4VarArr2 = o(oh3Var, U, new is4(hs4Var2));
                            break;
                        } else {
                            i17++;
                            is4VarArr3 = is4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i15++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    is4VarArr = is4VarArr3;
                    is4VarArr2 = new is4[0];
                    break;
                }
            }
            is4VarArr[i11] = is4VarArr2;
            i12 += is4VarArr2.length;
            i11++;
            is4VarArr3 = is4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        is4[][] is4VarArr4 = is4VarArr3;
        int size3 = list.size() + i12 + size2;
        dcc[] dccVarArr = new dcc[size3];
        x83[] x83VarArr = new x83[size3];
        int i18 = 0;
        int i19 = 0;
        while (i19 < size2) {
            int[] iArr7 = iArr6[i19];
            ArrayList arrayList3 = new ArrayList();
            for (int i20 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i20)).c);
            }
            int size4 = arrayList3.size();
            is4[] is4VarArr5 = new is4[size4];
            int i21 = 0;
            while (i21 < size4) {
                int i22 = size2;
                is4 is4Var = ((yk9) arrayList3.get(i21)).a;
                int i23 = i18;
                hs4 a = is4Var.a();
                a.W = pu3Var2.o(is4Var);
                is4VarArr5[i21] = new is4(a);
                i21++;
                size2 = i22;
                i18 = i23;
            }
            int i24 = size2;
            int i25 = i18;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j3 = iaVar3.a;
            if (j3 != -1) {
                j2 = Long.toString(j3);
            } else {
                j2 = ss9.j(i19, "unset:");
            }
            int i26 = i25 + 1;
            if (zArr3[i19]) {
                i3 = i25 + 2;
            } else {
                i3 = i26;
                i26 = -1;
            }
            int i27 = is4VarArr4[i19].length != 0 ? i3 : -1;
            l(vj2Var2, is4VarArr5);
            List list9 = list2;
            dccVarArr[i25] = new dcc(j2, is4VarArr5);
            int i28 = i25;
            x83VarArr[i28] = new x83(iaVar3.b, 0, iArr7, i25, i26, i27, is4VarArr4[i19].length, -1, null);
            int i29 = -1;
            if (i26 != -1) {
                String o = jo4.o(j2, ":emsg");
                hs4 hs4Var3 = new hs4();
                hs4Var3.a = o;
                hs4Var3.s = wm7.n("application/x-emsg");
                hs4Var3.m = j2;
                is4[] is4VarArr6 = new is4[z3];
                is4VarArr6[0] = new is4(hs4Var3);
                dccVarArr[i26] = new dcc(o, is4VarArr6);
                x83 x83Var = new x83(5, 1, iArr7, i28, -1, -1, -1, -1, null);
                i28 = i28;
                x83VarArr[i26] = x83Var;
                i29 = -1;
            }
            if (i27 != i29) {
                is4[] is4VarArr7 = is4VarArr4[i19];
                l(vj2Var2, is4VarArr7);
                int i30 = 0;
                while (i30 < is4VarArr7.length) {
                    is4 is4Var2 = is4VarArr7[i30];
                    is4[] is4VarArr8 = is4VarArr4[i19];
                    hs4 a2 = is4Var2.a();
                    a2.m = j2;
                    int i31 = i28;
                    is4VarArr8[i30] = new is4(a2);
                    x83VarArr[i27] = new x83(3, 1, iArr7, i31, -1, -1, -1, -1, is4Var2);
                    dccVarArr[i27] = new dcc(j2 + ":cc:" + i30, is4VarArr4[i19][i30]);
                    i27++;
                    i30++;
                    i28 = i31;
                }
                i3 += is4VarArr7.length;
            }
            i18 = i3;
            i19++;
            size2 = i24;
            vj2Var2 = vj2Var;
            pu3Var2 = pu3Var;
            list2 = list9;
            z3 = true;
        }
        int i32 = 0;
        while (i32 < list.size()) {
            h84 h84Var = (h84) list.get(i32);
            hs4 hs4Var4 = new hs4();
            hs4Var4.a = h84Var.a();
            hs4Var4.s = wm7.n("application/x-emsg");
            dccVarArr[i18] = new dcc(h84Var.a() + ":" + i32, new is4(hs4Var4));
            x83VarArr[i18] = new x83(5, 2, new int[0], -1, -1, -1, -1, i32, null);
            i32++;
            i18++;
        }
        Pair create = Pair.create(new ecc(dccVarArr), x83VarArr);
        this.s = (ecc) create.first;
        this.w = (x83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (!list.isEmpty() && !list2.isEmpty()) {
                is4 is4Var = ((yk9) list.get(0)).a;
                is4 is4Var2 = ((yk9) list2.get(0)).a;
                int i3 = is4Var.f & (-16385);
                int i4 = is4Var2.f & (-16385);
                if (Objects.equals(is4Var.d, is4Var2.d) && i3 == i4) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static oh3 i(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            oh3 oh3Var = (oh3) list.get(i);
            if (str.equals(oh3Var.a)) {
                return oh3Var;
            }
        }
        return null;
    }

    public static void l(vj2 vj2Var, is4[] is4VarArr) {
        String str;
        for (int i = 0; i < is4VarArr.length; i++) {
            is4 is4Var = is4VarArr[i];
            w41 w41Var = (w41) vj2Var.c;
            if (w41Var.b && ((ytf) w41Var.c).g(is4Var)) {
                hs4 a = is4Var.a();
                String str2 = is4Var.l;
                a.s = wm7.n("application/x-media3-cues");
                a.T = ((ytf) w41Var.c).y(is4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(is4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                is4Var = new is4(a);
            }
            is4VarArr[i] = is4Var;
        }
    }

    public static is4[] o(oh3 oh3Var, Pattern pattern, is4 is4Var) {
        String str = oh3Var.b;
        if (str == null) {
            return new is4[]{is4Var};
        }
        String str2 = smc.a;
        String[] split = str.split(";", -1);
        is4[] is4VarArr = new is4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new is4[]{is4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            hs4 a = is4Var.a();
            a.a = is4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            is4VarArr[i] = new is4(a);
        }
        return is4VarArr;
    }

    @Override
    public final void c(lha lhaVar) {
        this.H.c(this);
    }

    @Override
    public final boolean d() {
        return this.K.d();
    }

    @Override
    public final long e(defpackage.da4[] r37, boolean[] r38, defpackage.a2a[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y83.e(da4[], boolean[], a2a[], boolean[], long):long");
    }

    @Override
    public final void f() {
        this.P = true;
    }

    @Override
    public final long g() {
        return this.K.g();
    }

    @Override
    public final long h(long r19, defpackage.b8a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y83.h(long, b8a):long");
    }

    public final int j(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            x83[] x83VarArr = this.w;
            int i3 = x83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && x83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override
    public final void k() {
        this.n.b();
    }

    @Override
    public final long m(long j) {
        long j2;
        int i;
        zh0 zh0Var;
        boolean z;
        boolean J;
        int i2;
        boolean z2;
        zh0 zh0Var2;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length) {
            gk2 gk2Var = gk2VarArr[i3];
            y1a[] y1aVarArr = gk2Var.E;
            y1a y1aVar = gk2Var.y;
            y37 y37Var = gk2Var.r;
            ?? r14 = gk2Var.w;
            gk2Var.K = j;
            gk2Var.N = z3;
            gk2Var.O = z3;
            if (gk2Var.B()) {
                gk2Var.J = j;
                z2 = z3;
                i = i3;
            } else {
                ?? r15 = z3;
                while (true) {
                    if (r15 < r14.size()) {
                        zh0Var = (zh0) r14.get(r15);
                        int i4 = (zh0Var.h > j ? 1 : (zh0Var.h == j ? 0 : -1));
                        i = i3;
                        if (i4 == 0 && zh0Var.w == -9223372036854775807L) {
                            break;
                        }
                        if (i4 > 0) {
                            break;
                        }
                        r15++;
                        i3 = i;
                    } else {
                        i = i3;
                        break;
                    }
                }
                zh0Var = null;
                if (zh0Var != null) {
                    J = y1aVar.I(zh0Var.e(0));
                } else {
                    long g = gk2Var.g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = y1aVar.J(j, z);
                }
                if (J && (zh0Var2 = gk2Var.M) != null) {
                    i2 = 0;
                    if (zh0Var2.e(0) <= y1aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    gk2Var.L = gk2Var.E(y1aVar.v(), i2);
                    for (y1a y1aVar2 : y1aVarArr) {
                        y1aVar2.J(j, true);
                    }
                } else {
                    gk2Var.J = j;
                    gk2Var.S = false;
                    r14.clear();
                    gk2Var.L = 0;
                    if (y37Var.Y()) {
                        y1aVar.l();
                        for (y1a y1aVar3 : y1aVarArr) {
                            y1aVar3.l();
                        }
                        y37Var.s();
                    } else {
                        y37Var.d = null;
                        z2 = false;
                        y1aVar.G(false);
                        for (y1a y1aVar4 : gk2Var.E) {
                            y1aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        g84[] g84VarArr = this.J;
        int length2 = g84VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            g84 g84Var = g84VarArr[i5];
            int b = smc.b(g84Var.c, j, true);
            g84Var.h = b;
            if (g84Var.d && b == g84Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            g84Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        gk2[] gk2VarArr;
        for (gk2 gk2Var : this.I) {
            y1a y1aVar = gk2Var.y;
            if (!gk2Var.B()) {
                int i = y1aVar.q;
                y1aVar.k(j, true);
                int i2 = y1aVar.q;
                if (i2 > i) {
                    long r = y1aVar.r();
                    int i3 = 0;
                    while (true) {
                        y1a[] y1aVarArr = gk2Var.E;
                        if (i3 >= y1aVarArr.length) {
                            break;
                        }
                        y1aVarArr[i3].k(r, gk2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(gk2Var.E(i2, 0), gk2Var.L);
                if (min > 0) {
                    smc.Y(0, min, gk2Var.w);
                    gk2Var.L -= min;
                }
            }
        }
    }

    @Override
    public final long p() {
        gk2[] gk2VarArr;
        if (this.S) {
            boolean z = false;
            for (gk2 gk2Var : this.I) {
                gk2Var.getClass();
                try {
                    boolean z2 = gk2Var.O;
                    gk2Var.O = false;
                    z |= z2;
                } catch (Throwable th) {
                    gk2Var.O = false;
                    throw th;
                }
            }
            gk2[] gk2VarArr2 = this.I;
            int length = gk2VarArr2.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    if (gk2VarArr2[i].C()) {
                        break;
                    }
                    i++;
                } else {
                    this.S = false;
                    for (gk2 gk2Var2 : this.I) {
                        gk2Var2.Q = false;
                    }
                }
            }
            if (z) {
                return this.Q;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override
    public final void q(e07 e07Var, long j) {
        this.H = e07Var;
        e07Var.a(this);
    }

    @Override
    public final ecc s() {
        return this.s;
    }

    @Override
    public final boolean u(sh6 sh6Var) {
        return this.K.u(sh6Var);
    }

    @Override
    public final long v() {
        return this.K.v();
    }

    @Override
    public final void w(long j) {
        int i;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            gk2 gk2Var = gk2VarArr[i2];
            if (!gk2Var.r.Y()) {
                long d = this.L.d(this.M);
                y1a y1aVar = gk2Var.y;
                o7f.p(!gk2Var.r.Y());
                if (!gk2Var.B() && d != -9223372036854775807L && !gk2Var.w.isEmpty()) {
                    zh0 y = gk2Var.y();
                    long j2 = y.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = y.n;
                    }
                    if (j2 > d) {
                        long s = y1aVar.s();
                        if (s > d) {
                            y1aVar.m(Math.max(d, y1aVar.t() + 1));
                            y1a[] y1aVarArr = gk2Var.E;
                            int length2 = y1aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                y1a y1aVar2 = y1aVarArr[i3];
                                y1aVar2.m(Math.max(d, y1aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            gk2Var.h.A(d, gk2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.K.w(j);
    }
}
