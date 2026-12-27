package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class yvd extends awd {
    public final tq9 e;
    public final tq9 f;
    public final int[] g;
    public final int[] h;
    public final x06 i;

    public yvd(tq9 tq9Var, tq9 tq9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        tq9 tq9Var3 = tq9Var;
        int i3 = tq9Var3.d;
        int i4 = tq9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        r06 p = t06.p();
        int i7 = 0;
        while (i7 < i4) {
            zvd zvdVar = (zvd) tq9Var3.get(i7);
            if (i4 > i5 && Objects.equals(zvdVar.a, zvd.p)) {
                zvd zvdVar2 = new zvd();
                i = i7;
                i2 = i4;
                zvdVar2.b(new Object(), zvdVar.b, zvdVar.c, zvdVar.d, zvdVar.e, zvdVar.f, zvdVar.g, zvdVar.h, zvdVar.i, zvdVar.k, zvdVar.l, zvdVar.m, zvdVar.n, zvdVar.o);
                zvdVar2.j = zvdVar.j;
                zvdVar = zvdVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(zvdVar);
            i7 = i + 1;
            tq9Var3 = tq9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        r06 p2 = t06.p();
        HashMap hashMap = new HashMap(r0h.a(tq9Var2.d));
        for (int i8 = 0; i8 < tq9Var2.d; i8++) {
            xvd xvdVar = (xvd) tq9Var2.get(i8);
            if (xvdVar.b == null) {
                xvd xvdVar2 = new xvd();
                Object obj = xvdVar.a;
                Object obj2 = new Object();
                int i9 = xvdVar.c;
                long j = xvdVar.d;
                long j2 = xvdVar.e;
                ha haVar = ha.c;
                xvdVar2.h(obj, obj2, i9, j, j2, xvdVar.f);
                xvdVar = xvdVar2;
            }
            p2.c(xvdVar);
            Object obj3 = xvdVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = x06.b(hashMap);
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
        tq9 tq9Var = this.e;
        if (z) {
            return this.g[tq9Var.d - 1];
        }
        return tq9Var.d - 1;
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
    public final xvd f(int i, xvd xvdVar, boolean z) {
        xvd xvdVar2 = (xvd) this.f.get(i);
        Object obj = xvdVar2.a;
        Object obj2 = xvdVar2.b;
        int i2 = xvdVar2.c;
        long j = xvdVar2.d;
        long j2 = xvdVar2.e;
        ha haVar = ha.c;
        xvdVar.h(obj, obj2, i2, j, j2, xvdVar2.f);
        return xvdVar;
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
        Object obj = ((xvd) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final zvd m(int i, zvd zvdVar, long j) {
        zvd zvdVar2 = (zvd) this.e.get(i);
        zvdVar.b(zvdVar2.a, zvdVar2.b, zvdVar2.c, zvdVar2.d, zvdVar2.e, zvdVar2.f, zvdVar2.g, zvdVar2.h, zvdVar2.i, zvdVar2.k, zvdVar2.l, zvdVar2.m, zvdVar2.n, zvdVar2.o);
        zvdVar.j = zvdVar2.j;
        return zvdVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
