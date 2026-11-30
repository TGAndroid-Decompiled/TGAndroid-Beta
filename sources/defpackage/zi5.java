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
public final class zi5 implements ew6, rj5 {
    public final boolean E;
    public final sj8 F;
    public final bj4 G = new bj4(this, (byte) 7);
    public dw6 H;
    public int I;
    public s5c J;
    public yj5[] K;
    public yj5[] L;
    public int M;
    public or2 N;
    public final long O;
    public final ub3 a;
    public final yb3 b;
    public final pdd c;
    public final t6c d;
    public final cs3 e;
    public final zr3 f;
    public final obf h;
    public final kp n;
    public final wz6 r;
    public final IdentityHashMap s;
    public final du8 w;
    public final cj7 x;
    public final boolean y;

    public zi5(ub3 ub3Var, yb3 yb3Var, pdd pddVar, t6c t6cVar, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, wz6 wz6Var, cj7 cj7Var, boolean z, int i, sj8 sj8Var) {
        this.a = ub3Var;
        this.b = yb3Var;
        this.c = pddVar;
        this.d = t6cVar;
        this.e = cs3Var;
        this.f = zr3Var;
        this.h = obfVar;
        this.n = kpVar;
        this.r = wz6Var;
        this.x = cj7Var;
        this.y = z;
        this.E = i;
        this.F = sj8Var;
        cj7Var.getClass();
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        this.N = new or2(yc9Var, yc9Var);
        this.s = new IdentityHashMap();
        this.w = new du8();
        this.K = new yj5[0];
        this.L = new yj5[0];
        this.O = Long.MIN_VALUE;
    }

    public static np4 h(np4 np4Var, np4 np4Var2, boolean z) {
        fi7 fi7Var;
        int i;
        String str;
        String str2;
        sq5 sq5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        int i5 = -1;
        if (np4Var2 != null) {
            str2 = np4Var2.l;
            fi7Var = np4Var2.m;
            i2 = np4Var2.N;
            i = np4Var2.e;
            i3 = np4Var2.f;
            str = np4Var2.d;
            str3 = np4Var2.b;
            sq5Var = np4Var2.c;
        } else {
            String w = egc.w(1, np4Var.l);
            fi7Var = np4Var.m;
            if (z) {
                i2 = np4Var.N;
                i = np4Var.e;
                i3 = np4Var.f;
                str = np4Var.d;
                str3 = np4Var.b;
                str2 = w;
                sq5Var = np4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                sq5Var = yc9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = oi7.d(str2);
        if (z) {
            int i6 = np4Var.i;
            i5 = np4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        mp4 mp4Var = new mp4();
        mp4Var.a = np4Var.a;
        mp4Var.b = str3;
        mp4Var.c = sq5.q(sq5Var);
        mp4Var.r = oi7.n(np4Var.s);
        mp4Var.s = oi7.n(d);
        mp4Var.k = str2;
        mp4Var.l = fi7Var;
        mp4Var.i = i4;
        mp4Var.j = i5;
        mp4Var.M = i2;
        mp4Var.e = i;
        mp4Var.f = i3;
        mp4Var.d = str;
        return new np4(mp4Var);
    }

    @Override
    public final void a() {
        yj5[] yj5VarArr;
        sq5 sq5Var;
        long j;
        for (yj5 yj5Var : this.K) {
            wz6 wz6Var = yj5Var.s;
            wi5 wi5Var = yj5Var.d;
            ArrayList arrayList = yj5Var.E;
            if (!arrayList.isEmpty()) {
                yi5 yi5Var = (yi5) wue.b(arrayList);
                int c = wi5Var.c(yi5Var);
                int i = yi5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!yi5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        u0f.p(z);
                        ij5 b = wi5Var.g.b(yi5Var.y, false);
                        b.getClass();
                        sq5 sq5Var2 = b.r;
                        int i2 = (int) (yi5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < sq5Var2.size()) {
                                sq5Var = ((fj5) sq5Var2.get(i2)).y;
                            } else {
                                sq5Var = b.s;
                            }
                            j = ((dj5) sq5Var.get(i)).c;
                        }
                        yi5Var.b0 = j;
                    }
                } else if (c == 0) {
                    yj5Var.I.post(new qi5(yj5Var, yi5Var, (byte) 2));
                } else if (c == 2 && !yj5Var.k0 && wz6Var.X()) {
                    wz6Var.v();
                }
            }
        }
        this.H.h(this);
    }

    @Override
    public final boolean b(Uri uri, ed edVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        tj5 tj5Var;
        pc6 pc6Var;
        int u;
        boolean z4;
        tj5 tj5Var2;
        yj5[] yj5VarArr = this.K;
        int length = yj5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            yj5 yj5Var = yj5VarArr[i2];
            wi5 wi5Var = yj5Var.d;
            tj5[] tj5VarArr = wi5Var.e;
            HashMap hashMap = wi5Var.g.d;
            int length2 = tj5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                tj5 tj5Var3 = tj5VarArr[i3];
                xb3 xb3Var = (xb3) hashMap.get(uri);
                if (xb3Var != null) {
                    tj5Var = xb3Var.a;
                } else {
                    tj5Var = null;
                }
                if (tj5Var3.equals(tj5Var)) {
                    if (!z) {
                        oc6 a = wi5Var.a(uri);
                        yj5Var.r.getClass();
                        pc6Var = obf.u3(a, edVar);
                    } else {
                        pc6Var = null;
                    }
                    wi5Var.p = uri;
                    if (pc6Var != null) {
                        byte b = pc6Var.a;
                        xi5 xi5Var = wi5Var.h;
                        if (xi5Var == null || !xi5Var.k) {
                            xi5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = pc6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < tj5VarArr.length) {
                                        tj5 tj5Var4 = tj5VarArr[i4];
                                        z2 = z6;
                                        xb3 xb3Var2 = (xb3) hashMap.get(uri);
                                        if (xb3Var2 != null) {
                                            tj5Var2 = xb3Var2.a;
                                        } else {
                                            tj5Var2 = null;
                                        }
                                        if (tj5Var4.equals(tj5Var2)) {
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
                                if (i4 != -1 && (u = wi5Var.s.u(i4)) != -1 && wi5Var.s.p(u, j)) {
                                    xb3 xb3Var3 = (xb3) hashMap.get(uri);
                                    if (xb3Var3 != null) {
                                        z4 = xb3Var3.a(j, uri, null);
                                    } else {
                                        z4 = z2;
                                    }
                                    if (z4) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                llb.g(jl9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (xi5Var != null) {
                                wi5Var.s.f();
                                z3 = xi5Var.a(j);
                            } else {
                                xb3 xb3Var4 = (xb3) hashMap.get(uri);
                                if (xb3Var4 != null) {
                                    z3 = xb3Var4.a(j, uri, null);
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
        this.H.h(this);
        return z5;
    }

    @Override
    public final long c(defpackage.p74[] r41, boolean[] r42, defpackage.rw9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi5.c(p74[], boolean[], rw9[], boolean[], long):long");
    }

    @Override
    public final boolean e() {
        return this.N.e();
    }

    @Override
    public final long f() {
        return this.N.f();
    }

    public final defpackage.yj5 g(java.lang.String r18, int r19, defpackage.tj5[] r20, defpackage.np4[] r21, defpackage.np4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi5.g(java.lang.String, int, tj5[], np4[], np4, java.util.List, java.util.Map, long):yj5");
    }

    @Override
    public final long i(long j, s2a s2aVar) {
        ij5 ij5Var;
        long j2;
        yj5[] yj5VarArr = this.L;
        int length = yj5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            yj5 yj5Var = yj5VarArr[i];
            if (yj5Var.R == 2) {
                wi5 wi5Var = yj5Var.d;
                yb3 yb3Var = wi5Var.g;
                int d = wi5Var.s.d();
                tj5[] tj5VarArr = wi5Var.e;
                if (d < tj5VarArr.length && d != -1) {
                    ij5Var = yb3Var.b(tj5VarArr[wi5Var.s.m()].b(), true);
                } else {
                    ij5Var = null;
                }
                if (ij5Var != null) {
                    sq5 sq5Var = ij5Var.r;
                    if (!sq5Var.isEmpty()) {
                        long j3 = ij5Var.h - yb3Var.M;
                        long j4 = j - j3;
                        int d2 = egc.d(sq5Var, Long.valueOf(j4), true);
                        long j5 = ((fj5) sq5Var.get(d2)).e;
                        if (ij5Var.c && d2 != sq5Var.size() - 1) {
                            j2 = ((fj5) sq5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return s2aVar.a(j4, j5, j2) + j3;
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
        yj5[] yj5VarArr;
        for (yj5 yj5Var : this.K) {
            yj5Var.B();
            if (yj5Var.k0 && !yj5Var.U) {
                throw l18.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long l(long j) {
        yj5[] yj5VarArr = this.L;
        if (yj5VarArr.length > 0) {
            boolean F = yj5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                yj5[] yj5VarArr2 = this.L;
                if (i >= yj5VarArr2.length) {
                    break;
                }
                yj5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override
    public final void m(long j) {
        yj5[] yj5VarArr;
        for (yj5 yj5Var : this.L) {
            if (yj5Var.T && !yj5Var.z()) {
                int length = yj5Var.M.length;
                for (int i = 0; i < length; i++) {
                    yj5Var.M[i].k(j, yj5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long o() {
        return -9223372036854775807L;
    }

    @Override
    public final void p(dw6 dw6Var, long j) {
        String str;
        ub3 ub3Var;
        boolean z;
        Map map;
        yj5[] yj5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        sq5 sq5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = dw6Var;
        yb3 yb3Var = this.b;
        yb3Var.e.add(this);
        mj5 mj5Var = yb3Var.w;
        mj5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        sq5 c = yb3Var.c(0);
        c.getClass();
        sq5 c2 = yb3Var.c(2);
        c2.getClass();
        sq5 c3 = yb3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        ub3 ub3Var2 = this.a;
        boolean z6 = this.y;
        if (isEmpty) {
            str = "ID3";
            ub3Var = ub3Var2;
            z = z6;
            map = map3;
        } else {
            np4 np4Var = mj5Var.j;
            List list2 = mj5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                np4 np4Var2 = ((tj5) c.get(i6)).a.a;
                int i7 = np4Var2.B;
                String str2 = np4Var2.l;
                if (i7 <= 0 && egc.w(2, str2) == null) {
                    if (egc.w(1, str2) != null) {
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
            tj5[] tj5VarArr = new tj5[i3];
            np4[] np4VarArr = new np4[i3];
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
                    tj5 tj5Var = (tj5) c.get(i11);
                    tj5VarArr[i10] = tj5Var;
                    np4VarArr[i10] = tj5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = np4VarArr[0].l;
            int v = egc.v(2, str3);
            int i12 = 1;
            int v2 = egc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            yj5 g = g("main", (z7 || v2 <= 0) ? 0 : 0, tj5VarArr, np4VarArr, np4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    np4[] np4VarArr2 = new np4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        np4 np4Var3 = np4VarArr[i13];
                        np4[] np4VarArr3 = np4VarArr;
                        String w = egc.w(2, np4Var3.l);
                        String d = oi7.d(w);
                        mp4 mp4Var = new mp4();
                        mp4Var.a = np4Var3.a;
                        mp4Var.b = np4Var3.b;
                        mp4Var.c = sq5.q(np4Var3.c);
                        mp4Var.r = oi7.n(np4Var3.s);
                        mp4Var.s = oi7.n(d);
                        mp4Var.k = w;
                        mp4Var.l = np4Var3.m;
                        mp4Var.i = np4Var3.i;
                        mp4Var.j = np4Var3.j;
                        mp4Var.z = np4Var3.A;
                        mp4Var.A = np4Var3.B;
                        mp4Var.a(np4Var3.F);
                        mp4Var.e = np4Var3.e;
                        mp4Var.f = np4Var3.f;
                        mp4Var.K = np4Var3.L;
                        np4VarArr2[i13] = new np4(mp4Var);
                        i13++;
                        np4VarArr = np4VarArr3;
                        map3 = map3;
                    }
                    np4[] np4VarArr4 = np4VarArr;
                    map = map3;
                    arrayList4.add(new r5c("main", np4VarArr2));
                    if (v2 > 0 && (np4Var != null || c2.isEmpty())) {
                        mp4 a = h(np4VarArr4[0], np4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new r5c("main:audio", new np4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = jl9.j(i14, "main:cc:");
                            mp4 a2 = ub3Var2.e((np4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new r5c(j2, new np4(a2)));
                        }
                    }
                    ub3Var = ub3Var2;
                } else {
                    map = map3;
                    ub3Var = ub3Var2;
                    np4[] np4VarArr5 = new np4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        np4VarArr5[i15] = h(np4VarArr[i15], np4Var, true);
                    }
                    arrayList4.add(new r5c("main", np4VarArr5));
                }
                mp4 mp4Var2 = new mp4();
                str = "ID3";
                mp4Var2.a = str;
                mp4Var2.s = oi7.n("application/id3");
                mp4Var2.m = "main";
                r5c r5cVar = new r5c("main:id3", new np4(mp4Var2));
                arrayList4.add(r5cVar);
                g.D((r5c[]) arrayList4.toArray(new r5c[0]), arrayList4.indexOf(r5cVar));
            } else {
                map = map3;
                str = "ID3";
                ub3Var = ub3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((tj5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                sq5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((tj5) c2.get(i17)).a.c)) {
                        tj5 tj5Var2 = (tj5) c2.get(i17);
                        np4 np4Var4 = tj5Var2.a.a;
                        arrayList5.add(tj5Var2);
                        arrayList6.add(np4Var4);
                        if (egc.v(1, np4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = egc.a;
                arrayList = arrayList5;
                i2 = i16;
                sq5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                yj5 g2 = g(concat, 1, (tj5[]) arrayList5.toArray(new tj5[0]), (np4[]) arrayList6.toArray(new np4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    mp4 mp4Var3 = new mp4();
                    mp4Var3.a = str;
                    mp4Var3.s = oi7.n("application/id3");
                    mp4Var3.m = concat;
                    g2.D(new r5c[]{new r5c(concat, (np4[]) arrayList2.toArray(new np4[0])), new r5c(concat2, new np4(mp4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = sq5Var;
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
            String str6 = ((tj5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((tj5) c3.get(i19)).a.c)) {
                        tj5 tj5Var3 = (tj5) c3.get(i19);
                        arrayList7.add(tj5Var3);
                        arrayList8.add(tj5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                np4[] np4VarArr6 = (np4[]) arrayList8.toArray(new np4[0]);
                String str7 = egc.a;
                qq5 qq5Var = sq5.b;
                i = i18;
                yj5 g3 = g(concat3, 3, (tj5[]) arrayList7.toArray(new tj5[0]), np4VarArr6, null, yc9.e, map4, j);
                arrayList3.add(g3);
                int length = np4VarArr6.length;
                np4[] np4VarArr7 = new np4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    np4VarArr7[i20] = ub3Var.e(np4VarArr6[i20]);
                }
                g3.D(new r5c[]{new r5c(concat3, np4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        yj5[] yj5VarArr2 = (yj5[]) arrayList3.toArray(new yj5[0]);
        this.K = yj5VarArr2;
        this.I = yj5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            yj5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            yj5VarArr[i21].d.m = true;
            i21++;
        }
        for (yj5 yj5Var : yj5VarArr) {
            if (!yj5Var.U) {
                ed6 ed6Var = new ed6();
                ed6Var.a = yj5Var.g0;
                yj5Var.r(new fd6(ed6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final s5c q() {
        s5c s5cVar = this.J;
        s5cVar.getClass();
        return s5cVar;
    }

    @Override
    public final boolean r(fd6 fd6Var) {
        yj5[] yj5VarArr;
        if (this.J == null) {
            for (yj5 yj5Var : this.K) {
                if (!yj5Var.U) {
                    ed6 ed6Var = new ed6();
                    ed6Var.a = yj5Var.g0;
                    yj5Var.r(new fd6(ed6Var));
                }
            }
            return false;
        }
        return this.N.r(fd6Var);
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
