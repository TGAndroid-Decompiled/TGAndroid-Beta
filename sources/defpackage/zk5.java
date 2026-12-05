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
public final class zk5 implements gy6, rl5 {
    public final boolean E;
    public final vm8 F;
    public final yi4 G = new yi4(this, (byte) 9);
    public fy6 H;
    public int I;
    public g9c J;
    public yl5[] K;
    public yl5[] L;
    public int M;
    public at2 N;
    public final long O;
    public final hd3 a;
    public final ld3 b;
    public final p35 c;
    public final hac d;
    public final st3 e;
    public final pt3 f;
    public final fff h;
    public final xp n;
    public final z17 r;
    public final IdentityHashMap s;
    public final mc9 w;
    public final il7 x;
    public final boolean y;

    public zk5(hd3 hd3Var, ld3 ld3Var, p35 p35Var, hac hacVar, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, z17 z17Var, il7 il7Var, boolean z, int i, vm8 vm8Var) {
        this.a = hd3Var;
        this.b = ld3Var;
        this.c = p35Var;
        this.d = hacVar;
        this.e = st3Var;
        this.f = pt3Var;
        this.h = fffVar;
        this.n = xpVar;
        this.r = z17Var;
        this.x = il7Var;
        this.y = z;
        this.E = i;
        this.F = vm8Var;
        il7Var.getClass();
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        this.N = new at2(yf9Var, yf9Var);
        this.s = new IdentityHashMap();
        this.w = new mc9();
        this.K = new yl5[0];
        this.L = new yl5[0];
        this.O = Long.MIN_VALUE;
    }

    public static mr4 i(mr4 mr4Var, mr4 mr4Var2, boolean z) {
        lk7 lk7Var;
        int i;
        String str;
        String str2;
        rs5 rs5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        int i5 = -1;
        if (mr4Var2 != null) {
            str2 = mr4Var2.l;
            lk7Var = mr4Var2.m;
            i2 = mr4Var2.N;
            i = mr4Var2.e;
            i3 = mr4Var2.f;
            str = mr4Var2.d;
            str3 = mr4Var2.b;
            rs5Var = mr4Var2.c;
        } else {
            String w = wjc.w(1, mr4Var.l);
            lk7Var = mr4Var.m;
            if (z) {
                i2 = mr4Var.N;
                i = mr4Var.e;
                i3 = mr4Var.f;
                str = mr4Var.d;
                str3 = mr4Var.b;
                str2 = w;
                rs5Var = mr4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                rs5Var = yf9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = uk7.d(str2);
        if (z) {
            int i6 = mr4Var.i;
            i5 = mr4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        lr4 lr4Var = new lr4();
        lr4Var.a = mr4Var.a;
        lr4Var.b = str3;
        lr4Var.c = rs5.q(rs5Var);
        lr4Var.r = uk7.n(mr4Var.s);
        lr4Var.s = uk7.n(d);
        lr4Var.k = str2;
        lr4Var.l = lk7Var;
        lr4Var.i = i4;
        lr4Var.j = i5;
        lr4Var.M = i2;
        lr4Var.e = i;
        lr4Var.f = i3;
        lr4Var.d = str;
        return new mr4(lr4Var);
    }

    @Override
    public final void a() {
        yl5[] yl5VarArr;
        rs5 rs5Var;
        long j;
        for (yl5 yl5Var : this.K) {
            z17 z17Var = yl5Var.s;
            wk5 wk5Var = yl5Var.d;
            ArrayList arrayList = yl5Var.E;
            if (!arrayList.isEmpty()) {
                yk5 yk5Var = (yk5) oye.b(arrayList);
                int c = wk5Var.c(yk5Var);
                int i = yk5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!yk5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        q4f.p(z);
                        il5 b = wk5Var.g.b(yk5Var.y, false);
                        b.getClass();
                        rs5 rs5Var2 = b.r;
                        int i2 = (int) (yk5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < rs5Var2.size()) {
                                rs5Var = ((fl5) rs5Var2.get(i2)).y;
                            } else {
                                rs5Var = b.s;
                            }
                            j = ((dl5) rs5Var.get(i)).c;
                        }
                        yk5Var.b0 = j;
                    }
                } else if (c == 0) {
                    yl5Var.I.post(new oh5(yl5Var, yk5Var, (byte) 3));
                } else if (c == 2 && !yl5Var.k0 && z17Var.Z()) {
                    z17Var.w();
                }
            }
        }
        this.H.g(this);
    }

    @Override
    public final boolean b(Uri uri, md mdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        tl5 tl5Var;
        se6 se6Var;
        int u;
        boolean z4;
        tl5 tl5Var2;
        yl5[] yl5VarArr = this.K;
        int length = yl5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            yl5 yl5Var = yl5VarArr[i2];
            wk5 wk5Var = yl5Var.d;
            tl5[] tl5VarArr = wk5Var.e;
            HashMap hashMap = wk5Var.g.d;
            int length2 = tl5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                tl5 tl5Var3 = tl5VarArr[i3];
                kd3 kd3Var = (kd3) hashMap.get(uri);
                if (kd3Var != null) {
                    tl5Var = kd3Var.a;
                } else {
                    tl5Var = null;
                }
                if (tl5Var3.equals(tl5Var)) {
                    if (!z) {
                        re6 a = wk5Var.a(uri);
                        yl5Var.r.getClass();
                        se6Var = fff.u3(a, mdVar);
                    } else {
                        se6Var = null;
                    }
                    wk5Var.p = uri;
                    if (se6Var != null) {
                        byte b = se6Var.a;
                        xk5 xk5Var = wk5Var.h;
                        if (xk5Var == null || !xk5Var.k) {
                            xk5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = se6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < tl5VarArr.length) {
                                        tl5 tl5Var4 = tl5VarArr[i4];
                                        z2 = z6;
                                        kd3 kd3Var2 = (kd3) hashMap.get(uri);
                                        if (kd3Var2 != null) {
                                            tl5Var2 = kd3Var2.a;
                                        } else {
                                            tl5Var2 = null;
                                        }
                                        if (tl5Var4.equals(tl5Var2)) {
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
                                if (i4 != -1 && (u = wk5Var.s.u(i4)) != -1 && wk5Var.s.p(u, j)) {
                                    kd3 kd3Var3 = (kd3) hashMap.get(uri);
                                    if (kd3Var3 != null) {
                                        z4 = kd3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                xob.c(io9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (xk5Var != null) {
                                wk5Var.s.f();
                                z3 = xk5Var.a(j);
                            } else {
                                kd3 kd3Var4 = (kd3) hashMap.get(uri);
                                if (kd3Var4 != null) {
                                    z3 = kd3Var4.a(j, uri, null);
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
        this.H.g(this);
        return z5;
    }

    @Override
    public final long c(defpackage.f94[] r41, boolean[] r42, defpackage.rz9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk5.c(f94[], boolean[], rz9[], boolean[], long):long");
    }

    @Override
    public final long e() {
        return this.N.e();
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    public final defpackage.yl5 g(java.lang.String r18, int r19, defpackage.tl5[] r20, defpackage.mr4[] r21, defpackage.mr4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk5.g(java.lang.String, int, tl5[], mr4[], mr4, java.util.List, java.util.Map, long):yl5");
    }

    @Override
    public final long h(long j, t5a t5aVar) {
        il5 il5Var;
        long j2;
        yl5[] yl5VarArr = this.L;
        int length = yl5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            yl5 yl5Var = yl5VarArr[i];
            if (yl5Var.R == 2) {
                wk5 wk5Var = yl5Var.d;
                ld3 ld3Var = wk5Var.g;
                int d = wk5Var.s.d();
                tl5[] tl5VarArr = wk5Var.e;
                if (d < tl5VarArr.length && d != -1) {
                    il5Var = ld3Var.b(tl5VarArr[wk5Var.s.m()].b(), true);
                } else {
                    il5Var = null;
                }
                if (il5Var != null) {
                    rs5 rs5Var = il5Var.r;
                    if (!rs5Var.isEmpty()) {
                        long j3 = il5Var.h - ld3Var.M;
                        long j4 = j - j3;
                        int d2 = wjc.d(rs5Var, Long.valueOf(j4), true);
                        long j5 = ((fl5) rs5Var.get(d2)).e;
                        if (il5Var.c && d2 != rs5Var.size() - 1) {
                            j2 = ((fl5) rs5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return t5aVar.a(j4, j5, j2) + j3;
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
        yl5[] yl5VarArr;
        for (yl5 yl5Var : this.K) {
            yl5Var.C();
            if (yl5Var.k0 && !yl5Var.U) {
                throw o48.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long k(long j) {
        yl5[] yl5VarArr = this.L;
        if (yl5VarArr.length > 0) {
            boolean F = yl5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                yl5[] yl5VarArr2 = this.L;
                if (i >= yl5VarArr2.length) {
                    break;
                }
                yl5VarArr2[i].F(j, F);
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
        yl5[] yl5VarArr;
        for (yl5 yl5Var : this.L) {
            if (yl5Var.T && !yl5Var.z()) {
                int length = yl5Var.M.length;
                for (int i = 0; i < length; i++) {
                    yl5Var.M[i].k(j, yl5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long n() {
        return -9223372036854775807L;
    }

    @Override
    public final void o(fy6 fy6Var, long j) {
        String str;
        hd3 hd3Var;
        boolean z;
        Map map;
        yl5[] yl5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        rs5 rs5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = fy6Var;
        ld3 ld3Var = this.b;
        ld3Var.e.add(this);
        ml5 ml5Var = ld3Var.w;
        ml5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        rs5 c = ld3Var.c(0);
        c.getClass();
        rs5 c2 = ld3Var.c(2);
        c2.getClass();
        rs5 c3 = ld3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        hd3 hd3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            hd3Var = hd3Var2;
            z = z6;
            map = map3;
        } else {
            mr4 mr4Var = ml5Var.j;
            List list2 = ml5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                mr4 mr4Var2 = ((tl5) c.get(i6)).a.a;
                int i7 = mr4Var2.B;
                String str2 = mr4Var2.l;
                if (i7 <= 0 && wjc.w(2, str2) == null) {
                    if (wjc.w(1, str2) != null) {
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
            tl5[] tl5VarArr = new tl5[i3];
            mr4[] mr4VarArr = new mr4[i3];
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
                    tl5 tl5Var = (tl5) c.get(i11);
                    tl5VarArr[i10] = tl5Var;
                    mr4VarArr[i10] = tl5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = mr4VarArr[0].l;
            int v = wjc.v(2, str3);
            int i12 = 1;
            int v2 = wjc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            yl5 g = g("main", (z7 || v2 <= 0) ? 0 : 0, tl5VarArr, mr4VarArr, mr4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    mr4[] mr4VarArr2 = new mr4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        mr4 mr4Var3 = mr4VarArr[i13];
                        mr4[] mr4VarArr3 = mr4VarArr;
                        String w = wjc.w(2, mr4Var3.l);
                        String d = uk7.d(w);
                        lr4 lr4Var = new lr4();
                        lr4Var.a = mr4Var3.a;
                        lr4Var.b = mr4Var3.b;
                        lr4Var.c = rs5.q(mr4Var3.c);
                        lr4Var.r = uk7.n(mr4Var3.s);
                        lr4Var.s = uk7.n(d);
                        lr4Var.k = w;
                        lr4Var.l = mr4Var3.m;
                        lr4Var.i = mr4Var3.i;
                        lr4Var.j = mr4Var3.j;
                        lr4Var.z = mr4Var3.A;
                        lr4Var.A = mr4Var3.B;
                        lr4Var.a(mr4Var3.F);
                        lr4Var.e = mr4Var3.e;
                        lr4Var.f = mr4Var3.f;
                        lr4Var.K = mr4Var3.L;
                        mr4VarArr2[i13] = new mr4(lr4Var);
                        i13++;
                        mr4VarArr = mr4VarArr3;
                        map3 = map3;
                    }
                    mr4[] mr4VarArr4 = mr4VarArr;
                    map = map3;
                    arrayList4.add(new f9c("main", mr4VarArr2));
                    if (v2 > 0 && (mr4Var != null || c2.isEmpty())) {
                        lr4 a = i(mr4VarArr4[0], mr4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new f9c("main:audio", new mr4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = io9.j(i14, "main:cc:");
                            lr4 a2 = hd3Var2.e((mr4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new f9c(j2, new mr4(a2)));
                        }
                    }
                    hd3Var = hd3Var2;
                } else {
                    map = map3;
                    hd3Var = hd3Var2;
                    mr4[] mr4VarArr5 = new mr4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        mr4VarArr5[i15] = i(mr4VarArr[i15], mr4Var, true);
                    }
                    arrayList4.add(new f9c("main", mr4VarArr5));
                }
                lr4 lr4Var2 = new lr4();
                str = "ID3";
                lr4Var2.a = str;
                lr4Var2.s = uk7.n("application/id3");
                lr4Var2.m = "main";
                f9c f9cVar = new f9c("main:id3", new mr4(lr4Var2));
                arrayList4.add(f9cVar);
                g.D((f9c[]) arrayList4.toArray(new f9c[0]), arrayList4.indexOf(f9cVar));
            } else {
                map = map3;
                str = "ID3";
                hd3Var = hd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((tl5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                rs5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((tl5) c2.get(i17)).a.c)) {
                        tl5 tl5Var2 = (tl5) c2.get(i17);
                        mr4 mr4Var4 = tl5Var2.a.a;
                        arrayList5.add(tl5Var2);
                        arrayList6.add(mr4Var4);
                        if (wjc.v(1, mr4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = wjc.a;
                arrayList = arrayList5;
                i2 = i16;
                rs5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                yl5 g2 = g(concat, 1, (tl5[]) arrayList5.toArray(new tl5[0]), (mr4[]) arrayList6.toArray(new mr4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    lr4 lr4Var3 = new lr4();
                    lr4Var3.a = str;
                    lr4Var3.s = uk7.n("application/id3");
                    lr4Var3.m = concat;
                    g2.D(new f9c[]{new f9c(concat, (mr4[]) arrayList2.toArray(new mr4[0])), new f9c(concat2, new mr4(lr4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = rs5Var;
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
            String str6 = ((tl5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((tl5) c3.get(i19)).a.c)) {
                        tl5 tl5Var3 = (tl5) c3.get(i19);
                        arrayList7.add(tl5Var3);
                        arrayList8.add(tl5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                mr4[] mr4VarArr6 = (mr4[]) arrayList8.toArray(new mr4[0]);
                String str7 = wjc.a;
                ps5 ps5Var = rs5.b;
                i = i18;
                yl5 g3 = g(concat3, 3, (tl5[]) arrayList7.toArray(new tl5[0]), mr4VarArr6, null, yf9.e, map4, j);
                arrayList3.add(g3);
                int length = mr4VarArr6.length;
                mr4[] mr4VarArr7 = new mr4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    mr4VarArr7[i20] = hd3Var.e(mr4VarArr6[i20]);
                }
                g3.D(new f9c[]{new f9c(concat3, mr4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        yl5[] yl5VarArr2 = (yl5[]) arrayList3.toArray(new yl5[0]);
        this.K = yl5VarArr2;
        this.I = yl5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            yl5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            yl5VarArr[i21].d.m = true;
            i21++;
        }
        for (yl5 yl5Var : yl5VarArr) {
            if (!yl5Var.U) {
                hf6 hf6Var = new hf6();
                hf6Var.a = yl5Var.g0;
                yl5Var.r(new if6(hf6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final g9c q() {
        g9c g9cVar = this.J;
        g9cVar.getClass();
        return g9cVar;
    }

    @Override
    public final boolean r(if6 if6Var) {
        yl5[] yl5VarArr;
        if (this.J == null) {
            for (yl5 yl5Var : this.K) {
                if (!yl5Var.U) {
                    hf6 hf6Var = new hf6();
                    hf6Var.a = yl5Var.g0;
                    yl5Var.r(new if6(hf6Var));
                }
            }
            return false;
        }
        return this.N.r(if6Var);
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
