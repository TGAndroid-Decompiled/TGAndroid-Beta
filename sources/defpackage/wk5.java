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
public final class wk5 {
    public final hd3 a;
    public final g93 b;
    public final g93 c;
    public final mc9 d;
    public final tl5[] e;
    public final mr4[] f;
    public final ld3 g;
    public final xk5 h;
    public final f9c i;
    public final List j;
    public final vm8 l;
    public boolean m;
    public ii0 o;
    public Uri p;
    public Uri q;
    public boolean r;
    public f94 s;
    public final qj4 k = new qj4((byte) 3);
    public byte[] n = wjc.b;
    public long t = -9223372036854775807L;

    public wk5(hd3 hd3Var, ld3 ld3Var, tl5[] tl5VarArr, mr4[] mr4VarArr, p35 p35Var, hac hacVar, mc9 mc9Var, List list, vm8 vm8Var) {
        this.a = hd3Var;
        this.g = ld3Var;
        this.h = ld3Var.y;
        this.e = tl5VarArr;
        this.f = mr4VarArr;
        this.d = mc9Var;
        this.j = list;
        this.l = vm8Var;
        e93 e93Var = (e93) p35Var.a;
        g93 createDataSource = e93Var.createDataSource();
        this.b = createDataSource;
        if (hacVar != null) {
            createDataSource.addTransferListener(hacVar);
        }
        this.c = e93Var.createDataSource();
        this.i = new f9c("", mr4VarArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < tl5VarArr.length; i++) {
            if ((mr4VarArr[i].f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        f9c f9cVar = this.i;
        int[] e = kye.e(arrayList);
        ?? uh0Var = new uh0(0, f9cVar, e);
        uh0Var.h = uh0Var.e(f9cVar.d[e[0]]);
        this.s = uh0Var;
    }

    public static vk5 f(il5 il5Var, long j, int i) {
        long j2 = il5Var.k;
        rs5 rs5Var = il5Var.s;
        int i2 = (int) (j - j2);
        rs5 rs5Var2 = il5Var.r;
        if (i2 == rs5Var2.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < rs5Var.size()) {
                return new vk5((gl5) rs5Var.get(i), j, i);
            }
            return null;
        }
        fl5 fl5Var = (fl5) rs5Var2.get(i2);
        if (i == -1) {
            return new vk5(fl5Var, j, -1);
        }
        if (i < fl5Var.y.size()) {
            return new vk5((gl5) fl5Var.y.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < rs5Var2.size()) {
            return new vk5((gl5) rs5Var2.get(i3), j + 1, -1);
        }
        if (!rs5Var.isEmpty()) {
            return new vk5((gl5) rs5Var.get(0), j + 1, 0);
        }
        return null;
    }

    public final re6 a(Uri uri) {
        tl5 tl5Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        ld3 ld3Var = this.g;
        kd3 kd3Var = (kd3) ld3Var.d.get(uri);
        if (kd3Var != null) {
            tl5Var = kd3Var.a;
        } else {
            tl5Var = null;
        }
        tl5Var.getClass();
        HashMap hashMap = tl5Var.b;
        int size = hashMap.size();
        khc n = dt5.q(hashMap.values()).n();
        boolean z = false;
        int i = 0;
        while (n.hasNext()) {
            if (ld3Var.e(elapsedRealtime, (Uri) n.next())) {
                i++;
            }
        }
        int length = this.s.length();
        xk5 xk5Var = this.h;
        if (xk5Var != null && xk5Var.k) {
            z = true;
        }
        boolean z2 = z;
        return new re6(z2, size, i, length, d(elapsedRealtime, z2));
    }

    public final rq6[] b(yk5 yk5Var, long j) {
        int a;
        boolean z;
        List list;
        wk5 wk5Var = this;
        yk5 yk5Var2 = yk5Var;
        if (yk5Var2 == null) {
            a = -1;
        } else {
            a = wk5Var.i.a(yk5Var2.d);
        }
        int length = wk5Var.s.length();
        rq6[] rq6VarArr = new rq6[length];
        boolean z2 = false;
        int i = 0;
        while (i < length) {
            int j2 = wk5Var.s.j(i);
            Uri b = wk5Var.e[j2].b();
            ld3 ld3Var = wk5Var.g;
            if (!ld3Var.g(b)) {
                rq6VarArr[i] = rq6.z;
            } else {
                il5 b2 = ld3Var.b(b, z2);
                b2.getClass();
                long j3 = b2.h - ld3Var.M;
                if (j2 != a) {
                    z = true;
                } else {
                    z = z2;
                }
                Pair e = wk5Var.e(yk5Var2, z, b2, j3, j);
                long longValue = ((Long) e.first).longValue();
                int intValue = ((Integer) e.second).intValue();
                long j4 = b2.k;
                rs5 rs5Var = b2.s;
                rs5 rs5Var2 = b2.r;
                int i2 = (int) (longValue - j4);
                if (i2 >= 0 && rs5Var2.size() >= i2) {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < rs5Var2.size()) {
                        if (intValue != -1) {
                            fl5 fl5Var = (fl5) rs5Var2.get(i2);
                            if (intValue == 0) {
                                arrayList.add(fl5Var);
                            } else if (intValue < fl5Var.y.size()) {
                                rs5 rs5Var3 = fl5Var.y;
                                arrayList.addAll(rs5Var3.subList(intValue, rs5Var3.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(rs5Var2.subList(i2, rs5Var2.size()));
                        intValue = 0;
                    }
                    if (b2.n != -9223372036854775807L) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < rs5Var.size()) {
                            arrayList.addAll(rs5Var.subList(intValue, rs5Var.size()));
                        }
                    }
                    list = DesugarCollections.unmodifiableList(arrayList);
                } else {
                    ps5 ps5Var = rs5.b;
                    list = yf9.e;
                }
                rq6VarArr[i] = new tk5(j3, list);
            }
            i++;
            wk5Var = this;
            yk5Var2 = yk5Var;
            z2 = false;
        }
        return rq6VarArr;
    }

    public final int c(yk5 yk5Var) {
        rs5 rs5Var;
        int i = yk5Var.F;
        if (i != -1) {
            il5 b = this.g.b(yk5Var.y, false);
            b.getClass();
            rs5 rs5Var2 = b.r;
            int i2 = (int) (yk5Var.s - b.k);
            if (i2 >= 0) {
                if (i2 < rs5Var2.size()) {
                    rs5Var = ((fl5) rs5Var2.get(i2)).y;
                } else {
                    rs5Var = b.s;
                }
                if (i < rs5Var.size()) {
                    dl5 dl5Var = (dl5) rs5Var.get(i);
                    if (dl5Var.y) {
                        return 0;
                    }
                    if (Objects.equals(Uri.parse(saf.c(b.a, dl5Var.a)), yk5Var.b.a)) {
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
        f94 f94Var = this.s;
        int length = f94Var.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int j2 = f94Var.j(i2);
            tl5[] tl5VarArr = this.e;
            ld3 ld3Var = this.g;
            if (z) {
                if (!f94Var.a(i2, j) && !ld3Var.e(j, tl5VarArr[j2].b())) {
                }
                i++;
            } else {
                if (!f94Var.a(i2, j) && !ld3Var.f(tl5VarArr[j2], j)) {
                }
                i++;
            }
        }
        return i;
    }

    public final android.util.Pair e(defpackage.yk5 r17, boolean r18, defpackage.il5 r19, long r20, long r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk5.e(yk5, boolean, il5, long, long):android.util.Pair");
    }

    public final sk5 g(Uri uri, int i, boolean z) {
        su4 su4Var = (su4) this.k.b;
        if (uri == null) {
            return null;
        }
        byte[] bArr = (byte[]) su4Var.remove(uri);
        if (bArr != null) {
            byte[] bArr2 = (byte[]) su4Var.put(uri, bArr);
            return null;
        }
        m93 m93Var = new m93(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        mr4 mr4Var = this.f[i];
        int o = this.s.o();
        Object r = this.s.r();
        byte[] bArr3 = this.n;
        ?? gj2Var = new gj2(this.c, m93Var, 3, mr4Var, o, r, -9223372036854775807L, -9223372036854775807L, null);
        if (bArr3 == null) {
            bArr3 = wjc.b;
        }
        gj2Var.s = bArr3;
        return gj2Var;
    }
}
