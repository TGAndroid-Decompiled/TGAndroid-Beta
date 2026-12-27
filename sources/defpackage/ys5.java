package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
public final class ys5 implements c77, qt5 {
    public final boolean H;
    public final ex8 I;
    public final kc5 J = new kc5(this, (byte) 2);
    public b77 K;
    public int L;
    public w5e M;
    public xt5[] N;
    public xt5[] O;
    public int P;
    public uv2 Q;
    public long R;
    public final vg3 a;
    public final zg3 b;
    public final xv6 c;
    public final w6e d;
    public final fy3 e;
    public final cy3 f;
    public final yhg h;
    public final jr n;
    public final t63 r;
    public final IdentityHashMap s;
    public final h35 w;
    public final zn2 x;
    public final boolean y;

    public ys5(vg3 vg3Var, zg3 zg3Var, xv6 xv6Var, w6e w6eVar, fy3 fy3Var, cy3 cy3Var, yhg yhgVar, jr jrVar, t63 t63Var, zn2 zn2Var, boolean z, int i, ex8 ex8Var) {
        this.a = vg3Var;
        this.b = zg3Var;
        this.c = xv6Var;
        this.d = w6eVar;
        this.e = fy3Var;
        this.f = cy3Var;
        this.h = yhgVar;
        this.n = jrVar;
        this.r = t63Var;
        this.x = zn2Var;
        this.y = z;
        this.H = i;
        this.I = ex8Var;
        zn2Var.getClass();
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        this.Q = new uv2(tq9Var, tq9Var);
        this.s = new IdentityHashMap();
        this.w = new h35((byte) 1);
        this.N = new xt5[0];
        this.O = new xt5[0];
        this.R = Long.MIN_VALUE;
    }

    public static cx4 j(cx4 cx4Var, cx4 cx4Var2, boolean z) {
        mt7 mt7Var;
        int i;
        String str;
        String str2;
        t06 t06Var;
        int i2;
        int i3;
        String str3;
        int i4;
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        int i5 = -1;
        if (cx4Var2 != null) {
            str2 = cx4Var2.l;
            mt7Var = cx4Var2.m;
            i2 = cx4Var2.N;
            i = cx4Var2.e;
            i3 = cx4Var2.f;
            str = cx4Var2.d;
            str3 = cx4Var2.b;
            t06Var = cx4Var2.c;
        } else {
            String y = ghe.y(1, cx4Var.l);
            mt7Var = cx4Var.m;
            if (z) {
                i2 = cx4Var.N;
                i = cx4Var.e;
                i3 = cx4Var.f;
                str = cx4Var.d;
                str3 = cx4Var.b;
                str2 = y;
                t06Var = cx4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                t06Var = tq9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = vt7.d(str2);
        if (z) {
            int i6 = cx4Var.i;
            i5 = cx4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        bx4 bx4Var = new bx4();
        bx4Var.a = cx4Var.a;
        bx4Var.b = str3;
        bx4Var.c = t06.q(t06Var);
        bx4Var.r = vt7.n(cx4Var.s);
        bx4Var.s = vt7.n(d);
        bx4Var.k = str2;
        bx4Var.l = mt7Var;
        bx4Var.i = i4;
        bx4Var.j = i5;
        bx4Var.M = i2;
        bx4Var.e = i;
        bx4Var.f = i3;
        bx4Var.d = str;
        return new cx4(bx4Var);
    }

    @Override
    public final void a() {
        xt5[] xt5VarArr;
        t06 t06Var;
        long j;
        for (xt5 xt5Var : this.N) {
            ta7 ta7Var = xt5Var.s;
            vs5 vs5Var = xt5Var.d;
            ArrayList arrayList = xt5Var.H;
            if (!arrayList.isEmpty()) {
                xs5 xs5Var = (xs5) hyg.c(arrayList);
                int c = vs5Var.c(xs5Var);
                int i = xs5Var.I;
                boolean z = true;
                if (c == 1) {
                    if (!xs5Var.g()) {
                        if (i == -1) {
                            z = false;
                        }
                        i4h.q(z);
                        ht5 b = vs5Var.g.b(xs5Var.y, false);
                        b.getClass();
                        t06 t06Var2 = b.r;
                        int i2 = (int) (xs5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < t06Var2.size()) {
                                t06Var = ((et5) t06Var2.get(i2)).y;
                            } else {
                                t06Var = b.s;
                            }
                            j = ((ct5) t06Var.get(i)).c;
                        }
                        xs5Var.e0 = j;
                    }
                } else if (c == 0) {
                    xt5Var.L.post(new xe5(xt5Var, xs5Var, (byte) 14));
                } else if (c == 2 && !xt5Var.n0 && ta7Var.b0()) {
                    ta7Var.r();
                }
            }
        }
        this.K.b0(this);
    }

    @Override
    public final boolean b(Uri uri, re reVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        st5 st5Var;
        in6 in6Var;
        int u;
        boolean z4;
        st5 st5Var2;
        xt5[] xt5VarArr = this.N;
        int length = xt5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            xt5 xt5Var = xt5VarArr[i2];
            vs5 vs5Var = xt5Var.d;
            st5[] st5VarArr = vs5Var.e;
            HashMap hashMap = vs5Var.g.d;
            int length2 = st5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                st5 st5Var3 = st5VarArr[i3];
                yg3 yg3Var = (yg3) hashMap.get(uri);
                if (yg3Var != null) {
                    st5Var = yg3Var.a;
                } else {
                    st5Var = null;
                }
                if (st5Var3.equals(st5Var)) {
                    if (!z) {
                        hn6 a = vs5Var.a(uri);
                        xt5Var.r.getClass();
                        in6Var = yhg.d(a, reVar);
                    } else {
                        in6Var = null;
                    }
                    vs5Var.p = uri;
                    if (in6Var != null) {
                        byte b = in6Var.a;
                        ws5 ws5Var = vs5Var.h;
                        if (ws5Var == null || !ws5Var.k) {
                            ws5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = in6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < st5VarArr.length) {
                                        st5 st5Var4 = st5VarArr[i4];
                                        z2 = z6;
                                        yg3 yg3Var2 = (yg3) hashMap.get(uri);
                                        if (yg3Var2 != null) {
                                            st5Var2 = yg3Var2.a;
                                        } else {
                                            st5Var2 = null;
                                        }
                                        if (st5Var4.equals(st5Var2)) {
                                            break;
                                        }
                                        i4++;
                                        z6 = z2;
                                    } else {
                                        z2 = z6;
                                        i4 = -1;
                                        break;
                                    }
                                }
                                if (i4 != -1 && (u = vs5Var.s.u(i4)) != -1 && vs5Var.s.p(u, j)) {
                                    yg3 yg3Var3 = (yg3) hashMap.get(uri);
                                    if (yg3Var3 != null) {
                                        z4 = yg3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                dld.b(ayb.i(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (ws5Var != null) {
                                vs5Var.s.f();
                                z3 = ws5Var.a(j);
                            } else {
                                yg3 yg3Var4 = (yg3) hashMap.get(uri);
                                if (yg3Var4 != null) {
                                    z3 = yg3Var4.a(j, uri, null);
                                }
                            }
                        }
                    }
                } else {
                    i3++;
                }
            }
            i = i2;
            z2 = false;
            z3 = z2;
            z5 |= z3;
            i2 = i + 1;
        }
        this.K.b0(this);
        return z5;
    }

    @Override
    public final long c(long j) {
        this.R = j;
        for (xt5 xt5Var : this.N) {
            xt5Var.H(j);
        }
        return j;
    }

    public final xt5 d(String str, int i, st5[] st5VarArr, cx4[] cx4VarArr, cx4 cx4Var, List list, Map map, long j) {
        xt5 xt5Var = new xt5(str, i, this.J, new vs5(this.a, this.b, st5VarArr, cx4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, cx4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        xt5Var.H(this.R);
        return xt5Var;
    }

    @Override
    public final long e(defpackage.ge4[] r41, boolean[] r42, defpackage.uaa[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys5.e(ge4[], boolean[], uaa[], boolean[], long):long");
    }

    @Override
    public final boolean f() {
        return this.Q.f();
    }

    @Override
    public final long h() {
        return this.Q.h();
    }

    @Override
    public final long i(long j, bha bhaVar) {
        ht5 ht5Var;
        long j2;
        xt5[] xt5VarArr = this.O;
        int length = xt5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            xt5 xt5Var = xt5VarArr[i];
            if (xt5Var.U == 2) {
                vs5 vs5Var = xt5Var.d;
                zg3 zg3Var = vs5Var.g;
                int d = vs5Var.s.d();
                st5[] st5VarArr = vs5Var.e;
                if (d < st5VarArr.length && d != -1) {
                    ht5Var = zg3Var.b(st5VarArr[vs5Var.s.m()].b(), true);
                } else {
                    ht5Var = null;
                }
                if (ht5Var != null) {
                    t06 t06Var = ht5Var.r;
                    if (!t06Var.isEmpty()) {
                        long j3 = ht5Var.h - zg3Var.P;
                        long j4 = j - j3;
                        int d2 = ghe.d(t06Var, Long.valueOf(j4), true);
                        long j5 = ((et5) t06Var.get(d2)).e;
                        if (ht5Var.c && d2 != t06Var.size() - 1) {
                            j2 = ((et5) t06Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return bhaVar.a(j4, j5, j2) + j3;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override
    public final void k() {
        xt5[] xt5VarArr;
        for (xt5 xt5Var : this.N) {
            xt5Var.C();
            if (xt5Var.n0 && !xt5Var.X) {
                throw we8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long l(long j) {
        xt5[] xt5VarArr = this.O;
        if (xt5VarArr.length > 0) {
            boolean F = xt5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                xt5[] xt5VarArr2 = this.O;
                if (i >= xt5VarArr2.length) {
                    break;
                }
                xt5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                this.w.a.clear();
            }
        }
        return j;
    }

    @Override
    public final void m(long j) {
        xt5[] xt5VarArr;
        for (xt5 xt5Var : this.O) {
            if (xt5Var.W && !xt5Var.A()) {
                int length = xt5Var.P.length;
                for (int i = 0; i < length; i++) {
                    xt5Var.P[i].k(j, xt5Var.h0[i]);
                }
            }
        }
    }

    @Override
    public final long o() {
        return -9223372036854775807L;
    }

    @Override
    public final void q(b77 b77Var, long j) {
        String str;
        vg3 vg3Var;
        boolean z;
        Map map;
        xt5[] xt5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        t06 t06Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.K = b77Var;
        zg3 zg3Var = this.b;
        zg3Var.e.add(this);
        lt5 lt5Var = zg3Var.w;
        lt5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        t06 c = zg3Var.c(0);
        c.getClass();
        t06 c2 = zg3Var.c(2);
        c2.getClass();
        t06 c3 = zg3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        vg3 vg3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            vg3Var = vg3Var2;
            z = z6;
            map = map3;
        } else {
            cx4 cx4Var = lt5Var.j;
            List list2 = lt5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                cx4 cx4Var2 = ((st5) c.get(i6)).a.a;
                int i7 = cx4Var2.B;
                String str2 = cx4Var2.l;
                if (i7 <= 0 && ghe.y(2, str2) == null) {
                    if (ghe.y(1, str2) != null) {
                        iArr[i6] = 1;
                        i5++;
                    } else {
                        iArr[i6] = -1;
                    }
                } else {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                }
            }
            int i8 = i5;
            if (i4 > 0) {
                z4 = false;
                i3 = i4;
                z3 = true;
            } else if (i8 < size) {
                int i9 = size - i8;
                z3 = false;
                i3 = i9;
                z4 = true;
            } else {
                z3 = false;
                z4 = false;
                i3 = size;
            }
            st5[] st5VarArr = new st5[i3];
            cx4[] cx4VarArr = new cx4[i3];
            int i10 = 0;
            boolean z7 = z3;
            int i11 = 0;
            while (i11 < c.size()) {
                if (z7) {
                    list = list2;
                    if (iArr[i11] != 2) {
                        i11++;
                        list2 = list;
                    }
                } else {
                    list = list2;
                }
                if (!z4 || iArr[i11] != 1) {
                    st5 st5Var = (st5) c.get(i11);
                    st5VarArr[i10] = st5Var;
                    cx4VarArr[i10] = st5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = cx4VarArr[0].l;
            int x = ghe.x(2, str3);
            int i12 = 1;
            int x2 = ghe.x(1, str3);
            if ((x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            xt5 d = d("main", (z7 || x2 <= 0) ? 0 : 0, st5VarArr, cx4VarArr, cx4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    cx4[] cx4VarArr2 = new cx4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        cx4 cx4Var3 = cx4VarArr[i13];
                        cx4[] cx4VarArr3 = cx4VarArr;
                        String y = ghe.y(2, cx4Var3.l);
                        String d2 = vt7.d(y);
                        bx4 bx4Var = new bx4();
                        bx4Var.a = cx4Var3.a;
                        bx4Var.b = cx4Var3.b;
                        bx4Var.c = t06.q(cx4Var3.c);
                        bx4Var.r = vt7.n(cx4Var3.s);
                        bx4Var.s = vt7.n(d2);
                        bx4Var.k = y;
                        bx4Var.l = cx4Var3.m;
                        bx4Var.i = cx4Var3.i;
                        bx4Var.j = cx4Var3.j;
                        bx4Var.z = cx4Var3.A;
                        bx4Var.A = cx4Var3.B;
                        bx4Var.a(cx4Var3.F);
                        bx4Var.e = cx4Var3.e;
                        bx4Var.f = cx4Var3.f;
                        bx4Var.K = cx4Var3.L;
                        cx4VarArr2[i13] = new cx4(bx4Var);
                        i13++;
                        cx4VarArr = cx4VarArr3;
                        map3 = map3;
                    }
                    cx4[] cx4VarArr4 = cx4VarArr;
                    map = map3;
                    arrayList4.add(new v5e("main", cx4VarArr2));
                    if (x2 > 0 && (cx4Var != null || c2.isEmpty())) {
                        bx4 a = j(cx4VarArr4[0], cx4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new v5e("main:audio", new cx4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String i15 = ayb.i(i14, "main:cc:");
                            bx4 a2 = vg3Var2.e((cx4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new v5e(i15, new cx4(a2)));
                        }
                    }
                    vg3Var = vg3Var2;
                } else {
                    map = map3;
                    vg3Var = vg3Var2;
                    cx4[] cx4VarArr5 = new cx4[i3];
                    for (int i16 = 0; i16 < i3; i16++) {
                        cx4VarArr5[i16] = j(cx4VarArr[i16], cx4Var, true);
                    }
                    arrayList4.add(new v5e("main", cx4VarArr5));
                }
                bx4 bx4Var2 = new bx4();
                str = "ID3";
                bx4Var2.a = str;
                bx4Var2.s = vt7.n("application/id3");
                bx4Var2.m = "main";
                v5e v5eVar = new v5e("main:id3", new cx4(bx4Var2));
                arrayList4.add(v5eVar);
                d.D((v5e[]) arrayList4.toArray(new v5e[0]), arrayList4.indexOf(v5eVar));
            } else {
                map = map3;
                str = "ID3";
                vg3Var = vg3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i17 = 0;
        while (i17 < c2.size()) {
            String str4 = ((st5) c2.get(i17)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i17;
                t06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i18 = 0; i18 < c2.size(); i18++) {
                    if (str4.equals(((st5) c2.get(i18)).a.c)) {
                        st5 st5Var2 = (st5) c2.get(i18);
                        cx4 cx4Var4 = st5Var2.a.a;
                        arrayList5.add(st5Var2);
                        arrayList6.add(cx4Var4);
                        if (ghe.x(1, cx4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ghe.a;
                arrayList = arrayList5;
                i2 = i17;
                t06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                xt5 d3 = d(concat, 1, (st5[]) arrayList5.toArray(new st5[0]), (cx4[]) arrayList6.toArray(new cx4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    bx4 bx4Var3 = new bx4();
                    bx4Var3.a = str;
                    bx4Var3.s = vt7.n("application/id3");
                    bx4Var3.m = concat;
                    d3.D(new v5e[]{new v5e(concat, (cx4[]) arrayList2.toArray(new cx4[0])), new v5e(concat2, new cx4(bx4Var3))}, 1);
                }
            }
            i17 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = t06Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.P = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i19 = 0;
        while (i19 < c3.size()) {
            String str6 = ((st5) c3.get(i19)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i19;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i20 = 0; i20 < c3.size(); i20++) {
                    if (str6.equals(((st5) c3.get(i20)).a.c)) {
                        st5 st5Var3 = (st5) c3.get(i20);
                        arrayList7.add(st5Var3);
                        arrayList8.add(st5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                cx4[] cx4VarArr6 = (cx4[]) arrayList8.toArray(new cx4[0]);
                String str7 = ghe.a;
                vv4 vv4Var = t06.b;
                i = i19;
                xt5 d4 = d(concat3, 3, (st5[]) arrayList7.toArray(new st5[0]), cx4VarArr6, null, tq9.e, map4, j);
                arrayList3.add(d4);
                int length = cx4VarArr6.length;
                cx4[] cx4VarArr7 = new cx4[length];
                for (int i21 = 0; i21 < length; i21++) {
                    cx4VarArr7[i21] = vg3Var.e(cx4VarArr6[i21]);
                }
                d4.D(new v5e[]{new v5e(concat3, cx4VarArr7)}, new int[0]);
            }
            i19 = i + 1;
        }
        xt5[] xt5VarArr2 = (xt5[]) arrayList3.toArray(new xt5[0]);
        this.N = xt5VarArr2;
        this.L = xt5VarArr2.length;
        int i22 = 0;
        while (true) {
            int i23 = this.P;
            xt5VarArr = this.N;
            if (i22 >= i23) {
                break;
            }
            xt5VarArr[i22].d.m = true;
            i22++;
        }
        for (xt5 xt5Var : xt5VarArr) {
            if (!xt5Var.X) {
                xn6 xn6Var = new xn6();
                xn6Var.a = xt5Var.j0;
                xt5Var.s(new yn6(xn6Var));
            }
        }
        this.O = this.N;
    }

    @Override
    public final w5e r() {
        w5e w5eVar = this.M;
        w5eVar.getClass();
        return w5eVar;
    }

    @Override
    public final boolean s(yn6 yn6Var) {
        xt5[] xt5VarArr;
        if (this.M == null) {
            for (xt5 xt5Var : this.N) {
                if (!xt5Var.X) {
                    xn6 xn6Var = new xn6();
                    xn6Var.a = xt5Var.j0;
                    xt5Var.s(new yn6(xn6Var));
                }
            }
            return false;
        }
        return this.Q.s(yn6Var);
    }

    @Override
    public final long t() {
        return this.Q.t();
    }

    @Override
    public final void v(long j) {
        this.Q.v(j);
    }

    @Override
    public final void g() {
    }
}
