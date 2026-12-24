package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class w4c extends y4c {
    public final gk9 e;
    public final gk9 f;
    public final int[] g;
    public final int[] h;
    public final pv5 i;

    public w4c(gk9 gk9Var, gk9 gk9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        gk9 gk9Var3 = gk9Var;
        int i3 = gk9Var3.d;
        int i4 = gk9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        uaf.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        iv5 p = lv5.p();
        int i7 = 0;
        while (i7 < i4) {
            x4c x4cVar = (x4c) gk9Var3.get(i7);
            if (i4 > i5 && Objects.equals(x4cVar.a, x4c.p)) {
                x4c x4cVar2 = new x4c();
                i = i7;
                i2 = i4;
                x4cVar2.b(new Object(), x4cVar.b, x4cVar.c, x4cVar.d, x4cVar.e, x4cVar.f, x4cVar.g, x4cVar.h, x4cVar.i, x4cVar.k, x4cVar.l, x4cVar.m, x4cVar.n, x4cVar.o);
                x4cVar2.j = x4cVar.j;
                x4cVar = x4cVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(x4cVar);
            i7 = i + 1;
            gk9Var3 = gk9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        iv5 p2 = lv5.p();
        HashMap hashMap = new HashMap(o7f.a(gk9Var2.d));
        for (int i8 = 0; i8 < gk9Var2.d; i8++) {
            v4c v4cVar = (v4c) gk9Var2.get(i8);
            if (v4cVar.b == null) {
                v4c v4cVar2 = new v4c();
                Object obj = v4cVar.a;
                Object obj2 = new Object();
                int i9 = v4cVar.c;
                long j = v4cVar.d;
                long j2 = v4cVar.e;
                ha haVar = ha.c;
                v4cVar2.h(obj, obj2, i9, j, j2, v4cVar.f);
                v4cVar = v4cVar2;
            }
            p2.c(v4cVar);
            Object obj3 = v4cVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = pv5.b(hashMap);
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
        gk9 gk9Var = this.e;
        if (z) {
            return this.g[gk9Var.d - 1];
        }
        return gk9Var.d - 1;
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
    public final v4c f(int i, v4c v4cVar, boolean z) {
        v4c v4cVar2 = (v4c) this.f.get(i);
        Object obj = v4cVar2.a;
        Object obj2 = v4cVar2.b;
        int i2 = v4cVar2.c;
        long j = v4cVar2.d;
        long j2 = v4cVar2.e;
        ha haVar = ha.c;
        v4cVar.h(obj, obj2, i2, j, j2, v4cVar2.f);
        return v4cVar;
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
        Object obj = ((v4c) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final x4c m(int i, x4c x4cVar, long j) {
        x4c x4cVar2 = (x4c) this.e.get(i);
        x4cVar.b(x4cVar2.a, x4cVar2.b, x4cVar2.c, x4cVar2.d, x4cVar2.e, x4cVar2.f, x4cVar2.g, x4cVar2.h, x4cVar2.i, x4cVar2.k, x4cVar2.l, x4cVar2.m, x4cVar2.n, x4cVar2.o);
        x4cVar.j = x4cVar2.j;
        return x4cVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
