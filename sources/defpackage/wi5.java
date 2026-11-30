package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class wi5 {
    public final ub3 a;
    public final t73 b;
    public final t73 c;
    public final du8 d;
    public final tj5[] e;
    public final np4[] f;
    public final yb3 g;
    public final xi5 h;
    public final r5c i;
    public final List j;
    public final sj8 l;
    public boolean m;
    public kh0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public p74 s;
    public final h44 k = new h44((byte) 5);
    public byte[] n = egc.b;
    public long t = -9223372036854775807L;

    public wi5(ub3 ub3Var, yb3 yb3Var, tj5[] tj5VarArr, np4[] np4VarArr, pdd pddVar, t6c t6cVar, du8 du8Var, List list, sj8 sj8Var) {
        this.a = ub3Var;
        this.g = yb3Var;
        this.h = yb3Var.y;
        this.e = tj5VarArr;
        this.f = np4VarArr;
        this.d = du8Var;
        this.j = list;
        this.l = sj8Var;
        r73 r73Var = (r73) pddVar.b;
        t73 createDataSource = r73Var.createDataSource();
        this.b = createDataSource;
        if (t6cVar != null) {
            createDataSource.addTransferListener(t6cVar);
        }
        this.c = r73Var.createDataSource();
        this.i = new r5c("", np4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < tj5VarArr.length; i++) {
            if ((np4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        r5c r5cVar = this.i;
        int[] e = que.e(arrayList);
        ?? wg0Var = new wg0(0, r5cVar, e);
        wg0Var.h = wg0Var.e(r5cVar.d[e[0]]);
        this.s = wg0Var;
    }

    public static vi5 f(ij5 ij5Var, long j, int i) {
        long j2 = ij5Var.k;
        sq5 sq5Var = ij5Var.s;
        int i2 = (int) (j - j2);
        sq5 sq5Var2 = ij5Var.r;
        if (i2 == sq5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < sq5Var.size()) {
                return new vi5((gj5) sq5Var.get(i), j, i);
            }
            return null;
        }
        fj5 fj5Var = (fj5) sq5Var2.get(i2);
        if (i == -1) {
            return new vi5(fj5Var, j, -1);
        }
        if (i < fj5Var.y.size()) {
            return new vi5((gj5) fj5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < sq5Var2.size()) {
            return new vi5((gj5) sq5Var2.get(i3), j + 1, -1);
        }
        if (!sq5Var.isEmpty()) {
            return new vi5((gj5) sq5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final oc6 a(Uri uri) {
        tj5 tj5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        yb3 yb3Var = this.g;
        xb3 xb3Var = (xb3) yb3Var.d.get(uri);
        if (xb3Var != null) {
            tj5Var = xb3Var.a;
        } else {
            tj5Var = null;
        }
        tj5Var.getClass();
        HashMap hashMap = tj5Var.b;
        int size = hashMap.size();
        tdc n = er5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (yb3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        xi5 xi5Var = this.h;
        if (xi5Var != null && xi5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new oc6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final no6[] b(yi5 yi5Var, long j) {
        int a;
        boolean z;
        List list;
        wi5 wi5Var = this;
        yi5 yi5Var2 = yi5Var;
        if (yi5Var2 == null) {
            a = -1;
        } else {
            a = wi5Var.i.a(yi5Var2.d);
        }
        int length = wi5Var.s.length();
        no6[] no6VarArr = new no6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = wi5Var.s.j(i);
            Uri b = wi5Var.e[j2].b();
            yb3 yb3Var = wi5Var.g;
            if (!yb3Var.g(b)) {
                no6VarArr[i] = no6.z;
            } else {
                ij5 b2 = yb3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - yb3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = wi5Var.e(yi5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                sq5 sq5Var = b2.s;
                sq5 sq5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && sq5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < sq5Var2.size()) {
                        if (intValue != -1) {
                            fj5 fj5Var = (fj5) sq5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(fj5Var);
                            } else if (intValue < fj5Var.y.size()) {
                                sq5 sq5Var3 = fj5Var.y;
                                arrayList.addAll(sq5Var3.subList(intValue, sq5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(sq5Var2.subList(i2, sq5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < sq5Var.size()) {
                            arrayList.addAll(sq5Var.subList(intValue, sq5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    qq5 qq5Var = sq5.b;
                    list = yc9.e;
                }
                no6VarArr[i] = new ti5(j3, list);
            }
            i++;
            wi5Var = this;
            yi5Var2 = yi5Var;
            z2 = false;
        }
        return no6VarArr;
    }

    public final int c(yi5 yi5Var) {
        sq5 sq5Var;
        int i = yi5Var.F;
        if (i != -1) {
            ij5 b = this.g.b(yi5Var.y, false);
            b.getClass();
            sq5 sq5Var2 = b.r;
            int i2 = (int) (yi5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < sq5Var2.size()) {
                    sq5Var = ((fj5) sq5Var2.get(i2)).y;
                } else {
                    sq5Var = b.s;
                }
                if (i < sq5Var.size()) {
                    dj5 dj5Var = (dj5) sq5Var.get(i);
                    if (dj5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(w6f.c(b.a, dj5Var.a)), yi5Var.b.a)) {
                        return 1;
                    }
                    return 2;
                }
                return 2;
            }
            return 1;
        }
        return 1;
    }

    public final int d(long j, boolean z) {
        p74 p74Var = this.s;
        int length = p74Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = p74Var.j(i2);
            tj5[] tj5VarArr = this.e;
            yb3 yb3Var = this.g;
            if (z) {
                if (!p74Var.a(i2, j) && !yb3Var.e(j, tj5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!p74Var.a(i2, j) && !yb3Var.f(tj5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.yi5 r17, boolean r18, defpackage.ij5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi5.e(yi5, boolean, ij5, long, long):android.util.Pair");
    }

    public final si5 g(Uri uri, int i, boolean z) {
        ts4 ts4Var = (ts4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) ts4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) ts4Var.put(uri, bArr);
            return null;
        }
        z73 z73Var = new z73(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        np4 np4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? ai2Var = new ai2(this.c, z73Var, 3, np4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = egc.b;
        }
        ai2Var.s = bArr3;
        return ai2Var;
    }
}
