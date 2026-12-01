package defpackage;

import android.net.Uri;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
public final class xj5 implements cx6, pk5 {
    public final boolean E;
    public final wk8 F;
    public final uh4 G = new uh4(this, (byte) 9);
    public bx6 H;
    public int I;
    public x6c J;
    public wk5[] K;
    public wk5[] L;
    public int M;
    public hs2 N;
    public final long O;
    public final oc3 a;
    public final sc3 b;
    public final m25 c;
    public final y7c d;
    public final xs3 e;
    public final us3 f;
    public final qcf h;
    public final jp n;
    public final v07 r;
    public final IdentityHashMap s;
    public final wm8 w;
    public final dk7 x;
    public final boolean y;

    public xj5(oc3 oc3Var, sc3 sc3Var, m25 m25Var, y7c y7cVar, xs3 xs3Var, us3 us3Var, qcf qcfVar, jp jpVar, v07 v07Var, dk7 dk7Var, boolean z, int i, wk8 wk8Var) {
        this.a = oc3Var;
        this.b = sc3Var;
        this.c = m25Var;
        this.d = y7cVar;
        this.e = xs3Var;
        this.f = us3Var;
        this.h = qcfVar;
        this.n = jpVar;
        this.r = v07Var;
        this.x = dk7Var;
        this.y = z;
        this.E = i;
        this.F = wk8Var;
        dk7Var.getClass();
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        this.N = new hs2(ce9Var, ce9Var);
        this.s = new IdentityHashMap();
        this.w = new wm8((byte) 22);
        this.K = new wk5[0];
        this.L = new wk5[0];
        this.O = Long.MIN_VALUE;
    }

    public static kq4 i(kq4 kq4Var, kq4 kq4Var2, boolean z) {
        gj7 gj7Var;
        int i;
        String str;
        String str2;
        pr5 pr5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        int i5 = -1;
        if (kq4Var2 != null) {
            str2 = kq4Var2.l;
            gj7Var = kq4Var2.m;
            i2 = kq4Var2.N;
            i = kq4Var2.e;
            i3 = kq4Var2.f;
            str = kq4Var2.d;
            str3 = kq4Var2.b;
            pr5Var = kq4Var2.c;
        } else {
            String w = jhc.w(1, kq4Var.l);
            gj7Var = kq4Var.m;
            if (z) {
                i2 = kq4Var.N;
                i = kq4Var.e;
                i3 = kq4Var.f;
                str = kq4Var.d;
                str3 = kq4Var.b;
                str2 = w;
                pr5Var = kq4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                pr5Var = ce9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = pj7.d(str2);
        if (z) {
            int i6 = kq4Var.i;
            i5 = kq4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        jq4 jq4Var = new jq4();
        jq4Var.a = kq4Var.a;
        jq4Var.b = str3;
        jq4Var.c = pr5.q(pr5Var);
        jq4Var.r = pj7.n(kq4Var.s);
        jq4Var.s = pj7.n(d);
        jq4Var.k = str2;
        jq4Var.l = gj7Var;
        jq4Var.i = i4;
        jq4Var.j = i5;
        jq4Var.M = i2;
        jq4Var.e = i;
        jq4Var.f = i3;
        jq4Var.d = str;
        return new kq4(jq4Var);
    }

    @Override
    public final void a() {
        wk5[] wk5VarArr;
        pr5 pr5Var;
        long j;
        for (wk5 wk5Var : this.K) {
            v07 v07Var = wk5Var.s;
            tj5 tj5Var = wk5Var.d;
            ArrayList arrayList = wk5Var.E;
            if (!arrayList.isEmpty()) {
                wj5 wj5Var = (wj5) zve.b(arrayList);
                int c = tj5Var.c(wj5Var);
                int i = wj5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!wj5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        x1f.p(z);
                        gk5 b = tj5Var.g.b(wj5Var.y, false);
                        b.getClass();
                        pr5 pr5Var2 = b.r;
                        int i2 = (int) (wj5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < pr5Var2.size()) {
                                pr5Var = ((dk5) pr5Var2.get(i2)).y;
                            } else {
                                pr5Var = b.s;
                            }
                            j = ((bk5) pr5Var.get(i)).c;
                        }
                        wj5Var.b0 = j;
                    }
                } else if (c == 0) {
                    wk5Var.I.post(new uj5(wk5Var, wj5Var, (byte) 1));
                } else if (c == 2 && !wk5Var.k0 && v07Var.Z()) {
                    v07Var.w();
                }
            }
        }
        this.H.z(this);
    }

    @Override
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        rk5 rk5Var;
        nd6 nd6Var;
        int u;
        boolean z4;
        rk5 rk5Var2;
        wk5[] wk5VarArr = this.K;
        int length = wk5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            wk5 wk5Var = wk5VarArr[i2];
            tj5 tj5Var = wk5Var.d;
            rk5[] rk5VarArr = tj5Var.e;
            HashMap hashMap = tj5Var.g.d;
            int length2 = rk5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                rk5 rk5Var3 = rk5VarArr[i3];
                rc3 rc3Var = (rc3) hashMap.get(uri);
                if (rc3Var != null) {
                    rk5Var = rc3Var.a;
                } else {
                    rk5Var = null;
                }
                if (rk5Var3.equals(rk5Var)) {
                    if (!z) {
                        md6 a = tj5Var.a(uri);
                        wk5Var.r.getClass();
                        nd6Var = qcf.u3(a, ddVar);
                    } else {
                        nd6Var = null;
                    }
                    tj5Var.p = uri;
                    if (nd6Var != null) {
                        byte b = nd6Var.a;
                        vj5 vj5Var = tj5Var.h;
                        if (vj5Var == null || !vj5Var.k) {
                            vj5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = nd6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < rk5VarArr.length) {
                                        rk5 rk5Var4 = rk5VarArr[i4];
                                        z2 = z6;
                                        rc3 rc3Var2 = (rc3) hashMap.get(uri);
                                        if (rc3Var2 != null) {
                                            rk5Var2 = rc3Var2.a;
                                        } else {
                                            rk5Var2 = null;
                                        }
                                        if (rk5Var4.equals(rk5Var2)) {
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
                                if (i4 != -1 && (u = tj5Var.s.u(i4)) != -1 && tj5Var.s.p(u, j)) {
                                    rc3 rc3Var3 = (rc3) hashMap.get(uri);
                                    if (rc3Var3 != null) {
                                        z4 = rc3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                qmb.g(mm9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (vj5Var != null) {
                                tj5Var.s.f();
                                z3 = vj5Var.a(j);
                            } else {
                                rc3 rc3Var4 = (rc3) hashMap.get(uri);
                                if (rc3Var4 != null) {
                                    z3 = rc3Var4.a(j, uri, null);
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
        this.H.z(this);
        return z5;
    }

    @Override
    public final long c(defpackage.l84[] r41, boolean[] r42, defpackage.tx9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj5.c(l84[], boolean[], tx9[], boolean[], long):long");
    }

    @Override
    public final long e() {
        return this.N.e();
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    public final defpackage.wk5 g(java.lang.String r18, int r19, defpackage.rk5[] r20, defpackage.kq4[] r21, defpackage.kq4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj5.g(java.lang.String, int, rk5[], kq4[], kq4, java.util.List, java.util.Map, long):wk5");
    }

    @Override
    public final long h(long j, u3a u3aVar) {
        gk5 gk5Var;
        long j2;
        wk5[] wk5VarArr = this.L;
        int length = wk5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            wk5 wk5Var = wk5VarArr[i];
            if (wk5Var.R == 2) {
                tj5 tj5Var = wk5Var.d;
                sc3 sc3Var = tj5Var.g;
                int d = tj5Var.s.d();
                rk5[] rk5VarArr = tj5Var.e;
                if (d < rk5VarArr.length && d != -1) {
                    gk5Var = sc3Var.b(rk5VarArr[tj5Var.s.m()].b(), true);
                } else {
                    gk5Var = null;
                }
                if (gk5Var != null) {
                    pr5 pr5Var = gk5Var.r;
                    if (!pr5Var.isEmpty()) {
                        long j3 = gk5Var.h - sc3Var.M;
                        long j4 = j - j3;
                        int d2 = jhc.d(pr5Var, Long.valueOf(j4), true);
                        long j5 = ((dk5) pr5Var.get(d2)).e;
                        if (gk5Var.c && d2 != pr5Var.size() - 1) {
                            j2 = ((dk5) pr5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return u3aVar.a(j4, j5, j2) + j3;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override
    public final void j() {
        wk5[] wk5VarArr;
        for (wk5 wk5Var : this.K) {
            wk5Var.C();
            if (wk5Var.k0 && !wk5Var.U) {
                throw p28.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long k(long j) {
        wk5[] wk5VarArr = this.L;
        if (wk5VarArr.length > 0) {
            boolean F = wk5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                wk5[] wk5VarArr2 = this.L;
                if (i >= wk5VarArr2.length) {
                    break;
                }
                wk5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void l(long j) {
        wk5[] wk5VarArr;
        for (wk5 wk5Var : this.L) {
            if (wk5Var.T && !wk5Var.z()) {
                int length = wk5Var.M.length;
                for (int i = 0; i < length; i++) {
                    wk5Var.M[i].k(j, wk5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long n() {
        return -9223372036854775807L;
    }

    @Override
    public final void o(bx6 bx6Var, long j) {
        String str;
        oc3 oc3Var;
        boolean z;
        Map map;
        wk5[] wk5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        pr5 pr5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = bx6Var;
        sc3 sc3Var = this.b;
        sc3Var.e.add(this);
        kk5 kk5Var = sc3Var.w;
        kk5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        pr5 c = sc3Var.c(0);
        c.getClass();
        pr5 c2 = sc3Var.c(2);
        c2.getClass();
        pr5 c3 = sc3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        oc3 oc3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            oc3Var = oc3Var2;
            z = z6;
            map = map3;
        } else {
            kq4 kq4Var = kk5Var.j;
            List list2 = kk5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                kq4 kq4Var2 = ((rk5) c.get(i6)).a.a;
                int i7 = kq4Var2.B;
                String str2 = kq4Var2.l;
                if (i7 <= 0 && jhc.w(2, str2) == null) {
                    if (jhc.w(1, str2) != null) {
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
            rk5[] rk5VarArr = new rk5[i3];
            kq4[] kq4VarArr = new kq4[i3];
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
                    rk5 rk5Var = (rk5) c.get(i11);
                    rk5VarArr[i10] = rk5Var;
                    kq4VarArr[i10] = rk5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = kq4VarArr[0].l;
            int v = jhc.v(2, str3);
            int i12 = 1;
            int v2 = jhc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            wk5 g = g("main", (z7 || v2 <= 0) ? 0 : 0, rk5VarArr, kq4VarArr, kq4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    kq4[] kq4VarArr2 = new kq4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        kq4 kq4Var3 = kq4VarArr[i13];
                        kq4[] kq4VarArr3 = kq4VarArr;
                        String w = jhc.w(2, kq4Var3.l);
                        String d = pj7.d(w);
                        jq4 jq4Var = new jq4();
                        jq4Var.a = kq4Var3.a;
                        jq4Var.b = kq4Var3.b;
                        jq4Var.c = pr5.q(kq4Var3.c);
                        jq4Var.r = pj7.n(kq4Var3.s);
                        jq4Var.s = pj7.n(d);
                        jq4Var.k = w;
                        jq4Var.l = kq4Var3.m;
                        jq4Var.i = kq4Var3.i;
                        jq4Var.j = kq4Var3.j;
                        jq4Var.z = kq4Var3.A;
                        jq4Var.A = kq4Var3.B;
                        jq4Var.a(kq4Var3.F);
                        jq4Var.e = kq4Var3.e;
                        jq4Var.f = kq4Var3.f;
                        jq4Var.K = kq4Var3.L;
                        kq4VarArr2[i13] = new kq4(jq4Var);
                        i13++;
                        kq4VarArr = kq4VarArr3;
                        map3 = map3;
                    }
                    kq4[] kq4VarArr4 = kq4VarArr;
                    map = map3;
                    arrayList4.add(new w6c("main", kq4VarArr2));
                    if (v2 > 0 && (kq4Var != null || c2.isEmpty())) {
                        jq4 a = i(kq4VarArr4[0], kq4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new w6c("main:audio", new kq4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = mm9.j(i14, "main:cc:");
                            jq4 a2 = oc3Var2.e((kq4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new w6c(j2, new kq4(a2)));
                        }
                    }
                    oc3Var = oc3Var2;
                } else {
                    map = map3;
                    oc3Var = oc3Var2;
                    kq4[] kq4VarArr5 = new kq4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        kq4VarArr5[i15] = i(kq4VarArr[i15], kq4Var, true);
                    }
                    arrayList4.add(new w6c("main", kq4VarArr5));
                }
                jq4 jq4Var2 = new jq4();
                str = "ID3";
                jq4Var2.a = str;
                jq4Var2.s = pj7.n("application/id3");
                jq4Var2.m = "main";
                w6c w6cVar = new w6c("main:id3", new kq4(jq4Var2));
                arrayList4.add(w6cVar);
                g.D((w6c[]) arrayList4.toArray(new w6c[0]), arrayList4.indexOf(w6cVar));
            } else {
                map = map3;
                str = "ID3";
                oc3Var = oc3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((rk5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                pr5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((rk5) c2.get(i17)).a.c)) {
                        rk5 rk5Var2 = (rk5) c2.get(i17);
                        kq4 kq4Var4 = rk5Var2.a.a;
                        arrayList5.add(rk5Var2);
                        arrayList6.add(kq4Var4);
                        if (jhc.v(1, kq4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = jhc.a;
                arrayList = arrayList5;
                i2 = i16;
                pr5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                wk5 g2 = g(concat, 1, (rk5[]) arrayList5.toArray(new rk5[0]), (kq4[]) arrayList6.toArray(new kq4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    jq4 jq4Var3 = new jq4();
                    jq4Var3.a = str;
                    jq4Var3.s = pj7.n("application/id3");
                    jq4Var3.m = concat;
                    g2.D(new w6c[]{new w6c(concat, (kq4[]) arrayList2.toArray(new kq4[0])), new w6c(concat2, new kq4(jq4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = pr5Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.M = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i18 = 0;
        while (i18 < c3.size()) {
            String str6 = ((rk5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((rk5) c3.get(i19)).a.c)) {
                        rk5 rk5Var3 = (rk5) c3.get(i19);
                        arrayList7.add(rk5Var3);
                        arrayList8.add(rk5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                kq4[] kq4VarArr6 = (kq4[]) arrayList8.toArray(new kq4[0]);
                String str7 = jhc.a;
                nr5 nr5Var = pr5.b;
                i = i18;
                wk5 g3 = g(concat3, 3, (rk5[]) arrayList7.toArray(new rk5[0]), kq4VarArr6, null, ce9.e, map4, j);
                arrayList3.add(g3);
                int length = kq4VarArr6.length;
                kq4[] kq4VarArr7 = new kq4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    kq4VarArr7[i20] = oc3Var.e(kq4VarArr6[i20]);
                }
                g3.D(new w6c[]{new w6c(concat3, kq4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        wk5[] wk5VarArr2 = (wk5[]) arrayList3.toArray(new wk5[0]);
        this.K = wk5VarArr2;
        this.I = wk5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            wk5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            wk5VarArr[i21].d.m = true;
            i21++;
        }
        for (wk5 wk5Var : wk5VarArr) {
            if (!wk5Var.U) {
                ce6 ce6Var = new ce6();
                ce6Var.a = wk5Var.g0;
                wk5Var.r(new de6(ce6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final x6c q() {
        x6c x6cVar = this.J;
        x6cVar.getClass();
        return x6cVar;
    }

    @Override
    public final boolean r(de6 de6Var) {
        wk5[] wk5VarArr;
        if (this.J == null) {
            for (wk5 wk5Var : this.K) {
                if (!wk5Var.U) {
                    ce6 ce6Var = new ce6();
                    ce6Var.a = wk5Var.g0;
                    wk5Var.r(new de6(ce6Var));
                }
            }
            return false;
        }
        return this.N.r(de6Var);
    }

    @Override
    public final long s() {
        return this.N.s();
    }

    @Override
    public final void t(long j) {
        this.N.t(j);
    }

    @Override
    public final void d() {
    }
}
