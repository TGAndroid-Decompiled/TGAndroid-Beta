package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class vvb extends xvb {
    public final yc9 e;
    public final yc9 f;
    public final int[] g;
    public final int[] h;
    public final wq5 i;

    public vvb(yc9 yc9Var, yc9 yc9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        yc9 yc9Var3 = yc9Var;
        int i3 = yc9Var3.d;
        int i4 = yc9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        pq5 p = sq5.p();
        int i7 = 0;
        while (i7 < i4) {
            wvb wvbVar = (wvb) yc9Var3.get(i7);
            if (i4 > i5 && Objects.equals(wvbVar.a, wvb.p)) {
                wvb wvbVar2 = new wvb();
                i = i7;
                i2 = i4;
                wvbVar2.b(new Object(), wvbVar.b, wvbVar.c, wvbVar.d, wvbVar.e, wvbVar.f, wvbVar.g, wvbVar.h, wvbVar.i, wvbVar.k, wvbVar.l, wvbVar.m, wvbVar.n, wvbVar.o);
                wvbVar2.j = wvbVar.j;
                wvbVar = wvbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(wvbVar);
            i7 = i + 1;
            yc9Var3 = yc9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        pq5 p2 = sq5.p();
        HashMap hashMap = new HashMap(qxe.a(yc9Var2.d));
        for (int i8 = 0; i8 < yc9Var2.d; i8++) {
            uvb uvbVar = (uvb) yc9Var2.get(i8);
            if (uvbVar.b == null) {
                uvb uvbVar2 = new uvb();
                Object obj = uvbVar.a;
                Object obj2 = new Object();
                int i9 = uvbVar.c;
                long j = uvbVar.d;
                long j2 = uvbVar.e;
                ea eaVar = ea.c;
                uvbVar2.h(obj, obj2, i9, j, j2, uvbVar.f);
                uvbVar = uvbVar2;
            }
            p2.c(uvbVar);
            Object obj3 = uvbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = wq5.b(hashMap);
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
        yc9 yc9Var = this.e;
        if (z) {
            return this.g[yc9Var.d - 1];
        }
        return yc9Var.d - 1;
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
    public final uvb f(int i, uvb uvbVar, boolean z) {
        uvb uvbVar2 = (uvb) this.f.get(i);
        Object obj = uvbVar2.a;
        Object obj2 = uvbVar2.b;
        int i2 = uvbVar2.c;
        long j = uvbVar2.d;
        long j2 = uvbVar2.e;
        ea eaVar = ea.c;
        uvbVar.h(obj, obj2, i2, j, j2, uvbVar2.f);
        return uvbVar;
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
        Object obj = ((uvb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final wvb m(int i, wvb wvbVar, long j) {
        wvb wvbVar2 = (wvb) this.e.get(i);
        wvbVar.b(wvbVar2.a, wvbVar2.b, wvbVar2.c, wvbVar2.d, wvbVar2.e, wvbVar2.f, wvbVar2.g, wvbVar2.h, wvbVar2.i, wvbVar2.k, wvbVar2.l, wvbVar2.m, wvbVar2.n, wvbVar2.o);
        wvbVar.j = wvbVar2.j;
        return wvbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
