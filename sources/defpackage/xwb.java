package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class xwb extends zwb {
    public final zd9 e;
    public final zd9 f;
    public final int[] g;
    public final int[] h;
    public final sr5 i;

    public xwb(zd9 zd9Var, zd9 zd9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        zd9 zd9Var3 = zd9Var;
        int i3 = zd9Var3.d;
        int i4 = zd9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        u1f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        lr5 p = or5.p();
        int i7 = 0;
        while (i7 < i4) {
            ywb ywbVar = (ywb) zd9Var3.get(i7);
            if (i4 > i5 && Objects.equals(ywbVar.a, ywb.p)) {
                ywb ywbVar2 = new ywb();
                i = i7;
                i2 = i4;
                ywbVar2.b(new Object(), ywbVar.b, ywbVar.c, ywbVar.d, ywbVar.e, ywbVar.f, ywbVar.g, ywbVar.h, ywbVar.i, ywbVar.k, ywbVar.l, ywbVar.m, ywbVar.n, ywbVar.o);
                ywbVar2.j = ywbVar.j;
                ywbVar = ywbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(ywbVar);
            i7 = i + 1;
            zd9Var3 = zd9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        lr5 p2 = or5.p();
        HashMap hashMap = new HashMap(sye.a(zd9Var2.d));
        for (int i8 = 0; i8 < zd9Var2.d; i8++) {
            wwb wwbVar = (wwb) zd9Var2.get(i8);
            if (wwbVar.b == null) {
                wwb wwbVar2 = new wwb();
                Object obj = wwbVar.a;
                Object obj2 = new Object();
                int i9 = wwbVar.c;
                long j = wwbVar.d;
                long j2 = wwbVar.e;
                da daVar = da.c;
                wwbVar2.h(obj, obj2, i9, j, j2, wwbVar.f);
                wwbVar = wwbVar2;
            }
            p2.c(wwbVar);
            Object obj3 = wwbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = sr5.b(hashMap);
    }

    @Override
    public final int a(boolean z) {
        if (p()) {
            return -1;
        }
        if (!z) {
            return 0;
        }
        return this.g[0];
    }

    @Override
    public final int b(Object obj) {
        Integer num = (Integer) this.i.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override
    public final int c(boolean z) {
        if (p()) {
            return -1;
        }
        zd9 zd9Var = this.e;
        if (z) {
            return this.g[zd9Var.d - 1];
        }
        return zd9Var.d - 1;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == c(z)) {
            if (i2 == 2) {
                return a(z);
            }
            return -1;
        } else if (z) {
            return this.g[this.h[i] + 1];
        } else {
            return i + 1;
        }
    }

    @Override
    public final wwb f(int i, wwb wwbVar, boolean z) {
        wwb wwbVar2 = (wwb) this.f.get(i);
        Object obj = wwbVar2.a;
        Object obj2 = wwbVar2.b;
        int i2 = wwbVar2.c;
        long j = wwbVar2.d;
        long j2 = wwbVar2.e;
        da daVar = da.c;
        wwbVar.h(obj, obj2, i2, j, j2, wwbVar2.f);
        return wwbVar;
    }

    @Override
    public final int h() {
        return this.f.d;
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == a(z)) {
            if (i2 == 2) {
                return c(z);
            }
            return -1;
        } else if (z) {
            return this.g[this.h[i] - 1];
        } else {
            return i - 1;
        }
    }

    @Override
    public final Object l(int i) {
        Object obj = ((wwb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final ywb m(int i, ywb ywbVar, long j) {
        ywb ywbVar2 = (ywb) this.e.get(i);
        ywbVar.b(ywbVar2.a, ywbVar2.b, ywbVar2.c, ywbVar2.d, ywbVar2.e, ywbVar2.f, ywbVar2.g, ywbVar2.h, ywbVar2.i, ywbVar2.k, ywbVar2.l, ywbVar2.m, ywbVar2.n, ywbVar2.o);
        ywbVar.j = ywbVar2.j;
        return ywbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
