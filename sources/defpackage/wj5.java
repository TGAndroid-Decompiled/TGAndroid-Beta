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
public final class wj5 implements bx6, ok5 {
    public final boolean E;
    public final yk8 F;
    public final th4 G = new th4(this, (byte) 9);
    public ax6 H;
    public int I;
    public z6c J;
    public vk5[] K;
    public vk5[] L;
    public int M;
    public hs2 N;
    public final long O;
    public final oc3 a;
    public final sc3 b;
    public final l25 c;
    public final a8c d;
    public final ws3 e;
    public final ts3 f;
    public final rcf h;
    public final jp n;
    public final u07 r;
    public final IdentityHashMap s;
    public final xm8 w;
    public final dk7 x;
    public final boolean y;

    public wj5(oc3 oc3Var, sc3 sc3Var, l25 l25Var, a8c a8cVar, ws3 ws3Var, ts3 ts3Var, rcf rcfVar, jp jpVar, u07 u07Var, dk7 dk7Var, boolean z, int i, yk8 yk8Var) {
        this.a = oc3Var;
        this.b = sc3Var;
        this.c = l25Var;
        this.d = a8cVar;
        this.e = ws3Var;
        this.f = ts3Var;
        this.h = rcfVar;
        this.n = jpVar;
        this.r = u07Var;
        this.x = dk7Var;
        this.y = z;
        this.E = i;
        this.F = yk8Var;
        dk7Var.getClass();
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        this.N = new hs2(de9Var, de9Var);
        this.s = new IdentityHashMap();
        this.w = new xm8((byte) 22);
        this.K = new vk5[0];
        this.L = new vk5[0];
        this.O = Long.MIN_VALUE;
    }

    public static jq4 i(jq4 jq4Var, jq4 jq4Var2, boolean z) {
        gj7 gj7Var;
        int i;
        String str;
        String str2;
        or5 or5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        int i5 = -1;
        if (jq4Var2 != null) {
            str2 = jq4Var2.l;
            gj7Var = jq4Var2.m;
            i2 = jq4Var2.N;
            i = jq4Var2.e;
            i3 = jq4Var2.f;
            str = jq4Var2.d;
            str3 = jq4Var2.b;
            or5Var = jq4Var2.c;
        } else {
            String w = mhc.w(1, jq4Var.l);
            gj7Var = jq4Var.m;
            if (z) {
                i2 = jq4Var.N;
                i = jq4Var.e;
                i3 = jq4Var.f;
                str = jq4Var.d;
                str3 = jq4Var.b;
                str2 = w;
                or5Var = jq4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                or5Var = de9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = pj7.d(str2);
        if (z) {
            int i6 = jq4Var.i;
            i5 = jq4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        iq4 iq4Var = new iq4();
        iq4Var.a = jq4Var.a;
        iq4Var.b = str3;
        iq4Var.c = or5.q(or5Var);
        iq4Var.r = pj7.n(jq4Var.s);
        iq4Var.s = pj7.n(d);
        iq4Var.k = str2;
        iq4Var.l = gj7Var;
        iq4Var.i = i4;
        iq4Var.j = i5;
        iq4Var.M = i2;
        iq4Var.e = i;
        iq4Var.f = i3;
        iq4Var.d = str;
        return new jq4(iq4Var);
    }

    @Override
    public final void a() {
        vk5[] vk5VarArr;
        or5 or5Var;
        long j;
        for (vk5 vk5Var : this.K) {
            u07 u07Var = vk5Var.s;
            sj5 sj5Var = vk5Var.d;
            ArrayList arrayList = vk5Var.E;
            if (!arrayList.isEmpty()) {
                vj5 vj5Var = (vj5) awe.b(arrayList);
                int c = sj5Var.c(vj5Var);
                int i = vj5Var.F;
                boolean z = true;
                if (c == 1) {
                    if (!vj5Var.h()) {
                        if (i == -1) {
                            z = false;
                        }
                        y1f.p(z);
                        fk5 b = sj5Var.g.b(vj5Var.y, false);
                        b.getClass();
                        or5 or5Var2 = b.r;
                        int i2 = (int) (vj5Var.s - b.k);
                        if (i2 < 0) {
                            j = 0;
                        } else {
                            if (i2 < or5Var2.size()) {
                                or5Var = ((ck5) or5Var2.get(i2)).y;
                            } else {
                                or5Var = b.s;
                            }
                            j = ((ak5) or5Var.get(i)).c;
                        }
                        vj5Var.b0 = j;
                    }
                } else if (c == 0) {
                    vk5Var.I.post(new tj5(vk5Var, vj5Var, (byte) 1));
                } else if (c == 2 && !vk5Var.k0 && u07Var.Z()) {
                    u07Var.w();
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
        qk5 qk5Var;
        md6 md6Var;
        int u;
        boolean z4;
        qk5 qk5Var2;
        vk5[] vk5VarArr = this.K;
        int length = vk5VarArr.length;
        int i2 = 0;
        boolean z5 = false;
        while (i2 < length) {
            vk5 vk5Var = vk5VarArr[i2];
            sj5 sj5Var = vk5Var.d;
            qk5[] qk5VarArr = sj5Var.e;
            HashMap hashMap = sj5Var.g.d;
            int length2 = qk5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                qk5 qk5Var3 = qk5VarArr[i3];
                rc3 rc3Var = (rc3) hashMap.get(uri);
                if (rc3Var != null) {
                    qk5Var = rc3Var.a;
                } else {
                    qk5Var = null;
                }
                if (qk5Var3.equals(qk5Var)) {
                    if (!z) {
                        ld6 a = sj5Var.a(uri);
                        vk5Var.r.getClass();
                        md6Var = rcf.u3(a, ddVar);
                    } else {
                        md6Var = null;
                    }
                    sj5Var.p = uri;
                    if (md6Var != null) {
                        byte b = md6Var.a;
                        uj5 uj5Var = sj5Var.h;
                        if (uj5Var == null || !uj5Var.k) {
                            uj5Var = null;
                        }
                        i = i2;
                        boolean z6 = false;
                        long j = md6Var.b;
                        if (b != 1) {
                            if (b == 2) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < qk5VarArr.length) {
                                        qk5 qk5Var4 = qk5VarArr[i4];
                                        z2 = z6;
                                        rc3 rc3Var2 = (rc3) hashMap.get(uri);
                                        if (rc3Var2 != null) {
                                            qk5Var2 = rc3Var2.a;
                                        } else {
                                            qk5Var2 = null;
                                        }
                                        if (qk5Var4.equals(qk5Var2)) {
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
                                if (i4 != -1 && (u = sj5Var.s.u(i4)) != -1 && sj5Var.s.p(u, j)) {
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
                                rmb.g(nm9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                        } else {
                            z2 = false;
                            if (uj5Var != null) {
                                sj5Var.s.f();
                                z3 = uj5Var.a(j);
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
    public final long c(defpackage.k84[] r41, boolean[] r42, defpackage.ux9[] r43, boolean[] r44, long r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj5.c(k84[], boolean[], ux9[], boolean[], long):long");
    }

    @Override
    public final long e() {
        return this.N.e();
    }

    @Override
    public final boolean f() {
        return this.N.f();
    }

    public final defpackage.vk5 g(java.lang.String r18, int r19, defpackage.qk5[] r20, defpackage.jq4[] r21, defpackage.jq4 r22, java.util.List r23, java.util.Map r24, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj5.g(java.lang.String, int, qk5[], jq4[], jq4, java.util.List, java.util.Map, long):vk5");
    }

    @Override
    public final long h(long j, v3a v3aVar) {
        fk5 fk5Var;
        long j2;
        vk5[] vk5VarArr = this.L;
        int length = vk5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            vk5 vk5Var = vk5VarArr[i];
            if (vk5Var.R == 2) {
                sj5 sj5Var = vk5Var.d;
                sc3 sc3Var = sj5Var.g;
                int d = sj5Var.s.d();
                qk5[] qk5VarArr = sj5Var.e;
                if (d < qk5VarArr.length && d != -1) {
                    fk5Var = sc3Var.b(qk5VarArr[sj5Var.s.m()].b(), true);
                } else {
                    fk5Var = null;
                }
                if (fk5Var != null) {
                    or5 or5Var = fk5Var.r;
                    if (!or5Var.isEmpty()) {
                        long j3 = fk5Var.h - sc3Var.M;
                        long j4 = j - j3;
                        int d2 = mhc.d(or5Var, Long.valueOf(j4), true);
                        long j5 = ((ck5) or5Var.get(d2)).e;
                        if (fk5Var.c && d2 != or5Var.size() - 1) {
                            j2 = ((ck5) or5Var.get(d2 + 1)).e;
                        } else {
                            j2 = j5;
                        }
                        return v3aVar.a(j4, j5, j2) + j3;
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
        vk5[] vk5VarArr;
        for (vk5 vk5Var : this.K) {
            vk5Var.C();
            if (vk5Var.k0 && !vk5Var.U) {
                throw q28.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override
    public final long k(long j) {
        vk5[] vk5VarArr = this.L;
        if (vk5VarArr.length > 0) {
            boolean F = vk5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                vk5[] vk5VarArr2 = this.L;
                if (i >= vk5VarArr2.length) {
                    break;
                }
                vk5VarArr2[i].F(j, F);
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
        vk5[] vk5VarArr;
        for (vk5 vk5Var : this.L) {
            if (vk5Var.T && !vk5Var.z()) {
                int length = vk5Var.M.length;
                for (int i = 0; i < length; i++) {
                    vk5Var.M[i].k(j, vk5Var.e0[i]);
                }
            }
        }
    }

    @Override
    public final long n() {
        return -9223372036854775807L;
    }

    @Override
    public final void o(ax6 ax6Var, long j) {
        String str;
        oc3 oc3Var;
        boolean z;
        Map map;
        vk5[] vk5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        or5 or5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        boolean z5;
        List list;
        this.H = ax6Var;
        sc3 sc3Var = this.b;
        sc3Var.e.add(this);
        jk5 jk5Var = sc3Var.w;
        jk5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        or5 c = sc3Var.c(0);
        c.getClass();
        or5 c2 = sc3Var.c(2);
        c2.getClass();
        or5 c3 = sc3Var.c(3);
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
            jq4 jq4Var = jk5Var.j;
            List list2 = jk5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                jq4 jq4Var2 = ((qk5) c.get(i6)).a.a;
                int i7 = jq4Var2.B;
                String str2 = jq4Var2.l;
                if (i7 <= 0 && mhc.w(2, str2) == null) {
                    if (mhc.w(1, str2) != null) {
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
            qk5[] qk5VarArr = new qk5[i3];
            jq4[] jq4VarArr = new jq4[i3];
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
                    qk5 qk5Var = (qk5) c.get(i11);
                    qk5VarArr[i10] = qk5Var;
                    jq4VarArr[i10] = qk5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = jq4VarArr[0].l;
            int v = mhc.v(2, str3);
            int i12 = 1;
            int v2 = mhc.v(1, str3);
            if ((v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            z = z6;
            vk5 g = g("main", (z7 || v2 <= 0) ? 0 : 0, qk5VarArr, jq4VarArr, jq4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z5) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    jq4[] jq4VarArr2 = new jq4[i3];
                    int i13 = 0;
                    while (i13 < i3) {
                        jq4 jq4Var3 = jq4VarArr[i13];
                        jq4[] jq4VarArr3 = jq4VarArr;
                        String w = mhc.w(2, jq4Var3.l);
                        String d = pj7.d(w);
                        iq4 iq4Var = new iq4();
                        iq4Var.a = jq4Var3.a;
                        iq4Var.b = jq4Var3.b;
                        iq4Var.c = or5.q(jq4Var3.c);
                        iq4Var.r = pj7.n(jq4Var3.s);
                        iq4Var.s = pj7.n(d);
                        iq4Var.k = w;
                        iq4Var.l = jq4Var3.m;
                        iq4Var.i = jq4Var3.i;
                        iq4Var.j = jq4Var3.j;
                        iq4Var.z = jq4Var3.A;
                        iq4Var.A = jq4Var3.B;
                        iq4Var.a(jq4Var3.F);
                        iq4Var.e = jq4Var3.e;
                        iq4Var.f = jq4Var3.f;
                        iq4Var.K = jq4Var3.L;
                        jq4VarArr2[i13] = new jq4(iq4Var);
                        i13++;
                        jq4VarArr = jq4VarArr3;
                        map3 = map3;
                    }
                    jq4[] jq4VarArr4 = jq4VarArr;
                    map = map3;
                    arrayList4.add(new y6c("main", jq4VarArr2));
                    if (v2 > 0 && (jq4Var != null || c2.isEmpty())) {
                        iq4 a = i(jq4VarArr4[0], jq4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new y6c("main:audio", new jq4(a)));
                    }
                    if (list3 != null) {
                        for (int i14 = 0; i14 < list3.size(); i14++) {
                            String j2 = nm9.j(i14, "main:cc:");
                            iq4 a2 = oc3Var2.e((jq4) list3.get(i14)).a();
                            a2.m = "main";
                            arrayList4.add(new y6c(j2, new jq4(a2)));
                        }
                    }
                    oc3Var = oc3Var2;
                } else {
                    map = map3;
                    oc3Var = oc3Var2;
                    jq4[] jq4VarArr5 = new jq4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        jq4VarArr5[i15] = i(jq4VarArr[i15], jq4Var, true);
                    }
                    arrayList4.add(new y6c("main", jq4VarArr5));
                }
                iq4 iq4Var2 = new iq4();
                str = "ID3";
                iq4Var2.a = str;
                iq4Var2.s = pj7.n("application/id3");
                iq4Var2.m = "main";
                y6c y6cVar = new y6c("main:id3", new jq4(iq4Var2));
                arrayList4.add(y6cVar);
                g.D((y6c[]) arrayList4.toArray(new y6c[0]), arrayList4.indexOf(y6cVar));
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
            String str4 = ((qk5) c2.get(i16)).a.c;
            str4.getClass();
            if (!hashSet2.add(str4)) {
                arrayList = arrayList5;
                i2 = i16;
                or5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            } else {
                arrayList5.clear();
                arrayList6.clear();
                boolean z8 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((qk5) c2.get(i17)).a.c)) {
                        qk5 qk5Var2 = (qk5) c2.get(i17);
                        jq4 jq4Var4 = qk5Var2.a.a;
                        arrayList5.add(qk5Var2);
                        arrayList6.add(jq4Var4);
                        if (mhc.v(1, jq4Var4.l) == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z8 &= z2;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = mhc.a;
                arrayList = arrayList5;
                i2 = i16;
                or5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                vk5 g2 = g(concat, 1, (qk5[]) arrayList5.toArray(new qk5[0]), (jq4[]) arrayList6.toArray(new jq4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z8) {
                    String concat2 = concat.concat(":id3");
                    iq4 iq4Var3 = new iq4();
                    iq4Var3.a = str;
                    iq4Var3.s = pj7.n("application/id3");
                    iq4Var3.m = concat;
                    g2.D(new y6c[]{new y6c(concat, (jq4[]) arrayList2.toArray(new jq4[0])), new y6c(concat2, new jq4(iq4Var3))}, 1);
                }
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = or5Var;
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
            String str6 = ((qk5) c3.get(i18)).a.c;
            str6.getClass();
            if (!hashSet3.add(str6)) {
                i = i18;
            } else {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((qk5) c3.get(i19)).a.c)) {
                        qk5 qk5Var3 = (qk5) c3.get(i19);
                        arrayList7.add(qk5Var3);
                        arrayList8.add(qk5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                jq4[] jq4VarArr6 = (jq4[]) arrayList8.toArray(new jq4[0]);
                String str7 = mhc.a;
                mr5 mr5Var = or5.b;
                i = i18;
                vk5 g3 = g(concat3, 3, (qk5[]) arrayList7.toArray(new qk5[0]), jq4VarArr6, null, de9.e, map4, j);
                arrayList3.add(g3);
                int length = jq4VarArr6.length;
                jq4[] jq4VarArr7 = new jq4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    jq4VarArr7[i20] = oc3Var.e(jq4VarArr6[i20]);
                }
                g3.D(new y6c[]{new y6c(concat3, jq4VarArr7)}, new int[0]);
            }
            i18 = i + 1;
        }
        vk5[] vk5VarArr2 = (vk5[]) arrayList3.toArray(new vk5[0]);
        this.K = vk5VarArr2;
        this.I = vk5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.M;
            vk5VarArr = this.K;
            if (i21 >= i22) {
                break;
            }
            vk5VarArr[i21].d.m = true;
            i21++;
        }
        for (vk5 vk5Var : vk5VarArr) {
            if (!vk5Var.U) {
                be6 be6Var = new be6();
                be6Var.a = vk5Var.g0;
                vk5Var.r(new ce6(be6Var));
            }
        }
        this.L = this.K;
    }

    @Override
    public final z6c q() {
        z6c z6cVar = this.J;
        z6cVar.getClass();
        return z6cVar;
    }

    @Override
    public final boolean r(ce6 ce6Var) {
        vk5[] vk5VarArr;
        if (this.J == null) {
            for (vk5 vk5Var : this.K) {
                if (!vk5Var.U) {
                    be6 be6Var = new be6();
                    be6Var.a = vk5Var.g0;
                    vk5Var.r(new ce6(be6Var));
                }
            }
            return false;
        }
        return this.N.r(ce6Var);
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
