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
public final class y83 implements c07, hha {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kq F;
    public final lu3 G;
    public b07 H;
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
    public final bdc c;
    public final ou3 d;
    public final yhf e;
    public final zha f;
    public final long h;
    public final jh6 n;
    public final v37 r;
    public final acc s;
    public final x83[] w;
    public final hn7 x;
    public final ap8 y;
    public boolean O = true;
    public gk2[] I = new gk2[0];
    public f84[] J = new f84[0];
    public final IdentityHashMap E = new IdentityHashMap();

    public y83(int i, u83 u83Var, zha zhaVar, int i2, vj2 vj2Var, bdc bdcVar, ou3 ou3Var, lu3 lu3Var, yhf yhfVar, kq kqVar, long j, jh6 jh6Var, v37 v37Var, hn7 hn7Var, yv9 yv9Var, cp8 cp8Var) {
        String j2;
        int i3;
        int[][] iArr;
        boolean[] zArr;
        hs4[][] hs4VarArr;
        hs4[] hs4VarArr2;
        oh3 i4;
        Integer num;
        vj2 vj2Var2 = vj2Var;
        ou3 ou3Var2 = ou3Var;
        this.a = i;
        this.L = u83Var;
        this.f = zhaVar;
        this.M = i2;
        this.b = vj2Var2;
        this.c = bdcVar;
        this.d = ou3Var2;
        this.G = lu3Var;
        this.e = yhfVar;
        this.F = kqVar;
        this.h = j;
        this.n = jh6Var;
        this.r = v37Var;
        this.x = hn7Var;
        boolean z = true;
        this.y = new ap8(u83Var, yv9Var, v37Var);
        int i5 = 0;
        hn7Var.getClass();
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        this.K = new ut2(ii9Var, ii9Var);
        lf8 b = u83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(e4f.a(size));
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
                String str2 = nmc.a;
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
            int[] e = f1f.e((Collection) arrayList.get(i10));
            iArr2[i10] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        hs4[][] hs4VarArr3 = new hs4[size2];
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
                    if (!((vk9) list7.get(i14)).d.isEmpty()) {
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
                        hs4VarArr = hs4VarArr3;
                        if ("urn:scte:dash:cc:cea-608:2015".equals(oh3Var.a)) {
                            gs4 gs4Var = new gs4();
                            gs4Var.s = tm7.n("application/cea-608");
                            gs4Var.a = d37.p(new StringBuilder(), iaVar2.a, ":cea608");
                            hs4VarArr2 = o(oh3Var, T, new hs4(gs4Var));
                            break;
                        } else if ("urn:scte:dash:cc:cea-708:2015".equals(oh3Var.a)) {
                            gs4 gs4Var2 = new gs4();
                            gs4Var2.s = tm7.n("application/cea-708");
                            gs4Var2.a = d37.p(new StringBuilder(), iaVar2.a, ":cea708");
                            hs4VarArr2 = o(oh3Var, U, new hs4(gs4Var2));
                            break;
                        } else {
                            i17++;
                            hs4VarArr3 = hs4VarArr;
                            zArr2 = zArr;
                        }
                    }
                    i15++;
                    iArr4 = iArr5;
                } else {
                    zArr = zArr2;
                    hs4VarArr = hs4VarArr3;
                    hs4VarArr2 = new hs4[0];
                    break;
                }
            }
            hs4VarArr[i11] = hs4VarArr2;
            i12 += hs4VarArr2.length;
            i11++;
            hs4VarArr3 = hs4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        hs4[][] hs4VarArr4 = hs4VarArr3;
        int size3 = list.size() + i12 + size2;
        zbc[] zbcVarArr = new zbc[size3];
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
            hs4[] hs4VarArr5 = new hs4[size4];
            int i21 = 0;
            while (i21 < size4) {
                int i22 = size2;
                hs4 hs4Var = ((vk9) arrayList3.get(i21)).a;
                int i23 = i18;
                gs4 a = hs4Var.a();
                a.W = ou3Var2.o(hs4Var);
                hs4VarArr5[i21] = new hs4(a);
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
                j2 = ps9.j(i19, "unset:");
            }
            int i26 = i25 + 1;
            if (zArr3[i19]) {
                i3 = i25 + 2;
            } else {
                i3 = i26;
                i26 = -1;
            }
            int i27 = hs4VarArr4[i19].length != 0 ? i3 : -1;
            l(vj2Var2, hs4VarArr5);
            List list9 = list2;
            zbcVarArr[i25] = new zbc(j2, hs4VarArr5);
            int i28 = i25;
            x83VarArr[i28] = new x83(iaVar3.b, 0, iArr7, i25, i26, i27, hs4VarArr4[i19].length, -1, null);
            int i29 = -1;
            if (i26 != -1) {
                String o = io4.o(j2, ":emsg");
                gs4 gs4Var3 = new gs4();
                gs4Var3.a = o;
                gs4Var3.s = tm7.n("application/x-emsg");
                gs4Var3.m = j2;
                hs4[] hs4VarArr6 = new hs4[z3];
                hs4VarArr6[0] = new hs4(gs4Var3);
                zbcVarArr[i26] = new zbc(o, hs4VarArr6);
                x83 x83Var = new x83(5, 1, iArr7, i28, -1, -1, -1, -1, null);
                i28 = i28;
                x83VarArr[i26] = x83Var;
                i29 = -1;
            }
            if (i27 != i29) {
                hs4[] hs4VarArr7 = hs4VarArr4[i19];
                l(vj2Var2, hs4VarArr7);
                int i30 = 0;
                while (i30 < hs4VarArr7.length) {
                    hs4 hs4Var2 = hs4VarArr7[i30];
                    hs4[] hs4VarArr8 = hs4VarArr4[i19];
                    gs4 a2 = hs4Var2.a();
                    a2.m = j2;
                    int i31 = i28;
                    hs4VarArr8[i30] = new hs4(a2);
                    x83VarArr[i27] = new x83(3, 1, iArr7, i31, -1, -1, -1, -1, hs4Var2);
                    zbcVarArr[i27] = new zbc(j2 + ":cc:" + i30, hs4VarArr4[i19][i30]);
                    i27++;
                    i30++;
                    i28 = i31;
                }
                i3 += hs4VarArr7.length;
            }
            i18 = i3;
            i19++;
            size2 = i24;
            vj2Var2 = vj2Var;
            ou3Var2 = ou3Var;
            list2 = list9;
            z3 = true;
        }
        int i32 = 0;
        while (i32 < list.size()) {
            g84 g84Var = (g84) list.get(i32);
            gs4 gs4Var4 = new gs4();
            gs4Var4.a = g84Var.a();
            gs4Var4.s = tm7.n("application/x-emsg");
            zbcVarArr[i18] = new zbc(g84Var.a() + ":" + i32, new hs4(gs4Var4));
            x83VarArr[i18] = new x83(5, 2, new int[0], -1, -1, -1, -1, i32, null);
            i32++;
            i18++;
        }
        Pair create = Pair.create(new acc(zbcVarArr), x83VarArr);
        this.s = (acc) create.first;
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
                hs4 hs4Var = ((vk9) list.get(0)).a;
                hs4 hs4Var2 = ((vk9) list2.get(0)).a;
                int i3 = hs4Var.f & (-16385);
                int i4 = hs4Var2.f & (-16385);
                if (Objects.equals(hs4Var.d, hs4Var2.d) && i3 == i4) {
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

    public static void l(vj2 vj2Var, hs4[] hs4VarArr) {
        String str;
        for (int i = 0; i < hs4VarArr.length; i++) {
            hs4 hs4Var = hs4VarArr[i];
            w41 w41Var = (w41) vj2Var.c;
            if (w41Var.b && ((utf) w41Var.c).g(hs4Var)) {
                gs4 a = hs4Var.a();
                String str2 = hs4Var.l;
                a.s = tm7.n("application/x-media3-cues");
                a.T = ((utf) w41Var.c).y(hs4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(hs4Var.t);
                if (str2 != null) {
                    str = " ".concat(str2);
                } else {
                    str = "";
                }
                sb.append(str);
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                hs4Var = new hs4(a);
            }
            hs4VarArr[i] = hs4Var;
        }
    }

    public static hs4[] o(oh3 oh3Var, Pattern pattern, hs4 hs4Var) {
        String str = oh3Var.b;
        if (str == null) {
            return new hs4[]{hs4Var};
        }
        String str2 = nmc.a;
        String[] split = str.split(";", -1);
        hs4[] hs4VarArr = new hs4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new hs4[]{hs4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            gs4 a = hs4Var.a();
            a.a = hs4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            hs4VarArr[i] = new hs4(a);
        }
        return hs4VarArr;
    }

    @Override
    public final void c(iha ihaVar) {
        this.H.c(this);
    }

    @Override
    public final boolean d() {
        return this.K.d();
    }

    @Override
    public final long e(defpackage.ca4[] r37, boolean[] r38, defpackage.x1a[] r39, boolean[] r40, long r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y83.e(ca4[], boolean[], x1a[], boolean[], long):long");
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
    public final long h(long r19, defpackage.y7a r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y83.h(long, y7a):long");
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
            v1a[] v1aVarArr = gk2Var.E;
            v1a v1aVar = gk2Var.y;
            v37 v37Var = gk2Var.r;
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
                    J = v1aVar.I(zh0Var.e(0));
                } else {
                    long g = gk2Var.g();
                    if (g != Long.MIN_VALUE && j >= g) {
                        z = false;
                    } else {
                        z = true;
                    }
                    J = v1aVar.J(j, z);
                }
                if (J && (zh0Var2 = gk2Var.M) != null) {
                    i2 = 0;
                    if (zh0Var2.e(0) <= v1aVar.v()) {
                        J = false;
                    }
                } else {
                    i2 = 0;
                }
                if (J) {
                    gk2Var.L = gk2Var.E(v1aVar.v(), i2);
                    for (v1a v1aVar2 : v1aVarArr) {
                        v1aVar2.J(j, true);
                    }
                } else {
                    gk2Var.J = j;
                    gk2Var.S = false;
                    r14.clear();
                    gk2Var.L = 0;
                    if (v37Var.Y()) {
                        v1aVar.l();
                        for (v1a v1aVar3 : v1aVarArr) {
                            v1aVar3.l();
                        }
                        v37Var.s();
                    } else {
                        v37Var.d = null;
                        z2 = false;
                        v1aVar.G(false);
                        for (v1a v1aVar4 : gk2Var.E) {
                            v1aVar4.G(false);
                        }
                    }
                }
                z2 = false;
            }
            i3 = i + 1;
            z3 = z2;
        }
        f84[] f84VarArr = this.J;
        int length2 = f84VarArr.length;
        for (int i5 = z3; i5 < length2; i5++) {
            f84 f84Var = f84VarArr[i5];
            int b = nmc.b(f84Var.c, j, true);
            f84Var.h = b;
            if (f84Var.d && b == f84Var.c.length) {
                j2 = j;
            } else {
                j2 = -9223372036854775807L;
            }
            f84Var.n = j2;
        }
        return j;
    }

    @Override
    public final void n(long j) {
        gk2[] gk2VarArr;
        for (gk2 gk2Var : this.I) {
            v1a v1aVar = gk2Var.y;
            if (!gk2Var.B()) {
                int i = v1aVar.q;
                v1aVar.k(j, true);
                int i2 = v1aVar.q;
                if (i2 > i) {
                    long r = v1aVar.r();
                    int i3 = 0;
                    while (true) {
                        v1a[] v1aVarArr = gk2Var.E;
                        if (i3 >= v1aVarArr.length) {
                            break;
                        }
                        v1aVarArr[i3].k(r, gk2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(gk2Var.E(i2, 0), gk2Var.L);
                if (min > 0) {
                    nmc.Y(0, min, gk2Var.w);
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
    public final void q(b07 b07Var, long j) {
        this.H = b07Var;
        b07Var.a(this);
    }

    @Override
    public final acc s() {
        return this.s;
    }

    @Override
    public final boolean u(ph6 ph6Var) {
        return this.K.u(ph6Var);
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
                v1a v1aVar = gk2Var.y;
                k7f.p(!gk2Var.r.Y());
                if (!gk2Var.B() && d != -9223372036854775807L && !gk2Var.w.isEmpty()) {
                    zh0 y = gk2Var.y();
                    long j2 = y.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = y.n;
                    }
                    if (j2 > d) {
                        long s = v1aVar.s();
                        if (s > d) {
                            v1aVar.m(Math.max(d, v1aVar.t() + 1));
                            v1a[] v1aVarArr = gk2Var.E;
                            int length2 = v1aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                v1a v1aVar2 = v1aVarArr[i3];
                                v1aVar2.m(Math.max(d, v1aVar2.t() + 1));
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
