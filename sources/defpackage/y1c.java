package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class y1c extends a2c {
    public final fi9 e;
    public final fi9 f;
    public final int[] g;
    public final int[] h;
    public final av5 i;

    public y1c(fi9 fi9Var, fi9 fi9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        fi9 fi9Var3 = fi9Var;
        int i3 = fi9Var3.d;
        int i4 = fi9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        a7f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        tu5 p = wu5.p();
        int i7 = 0;
        while (i7 < i4) {
            z1c z1cVar = (z1c) fi9Var3.get(i7);
            if (i4 > i5 && Objects.equals(z1cVar.a, z1c.p)) {
                z1c z1cVar2 = new z1c();
                i = i7;
                i2 = i4;
                z1cVar2.b(new Object(), z1cVar.b, z1cVar.c, z1cVar.d, z1cVar.e, z1cVar.f, z1cVar.g, z1cVar.h, z1cVar.i, z1cVar.k, z1cVar.l, z1cVar.m, z1cVar.n, z1cVar.o);
                z1cVar2.j = z1cVar.j;
                z1cVar = z1cVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(z1cVar);
            i7 = i + 1;
            fi9Var3 = fi9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        tu5 p2 = wu5.p();
        HashMap hashMap = new HashMap(u3f.a(fi9Var2.d));
        for (int i8 = 0; i8 < fi9Var2.d; i8++) {
            x1c x1cVar = (x1c) fi9Var2.get(i8);
            if (x1cVar.b == null) {
                x1c x1cVar2 = new x1c();
                Object obj = x1cVar.a;
                Object obj2 = new Object();
                int i9 = x1cVar.c;
                long j = x1cVar.d;
                long j2 = x1cVar.e;
                ha haVar = ha.c;
                x1cVar2.h(obj, obj2, i9, j, j2, x1cVar.f);
                x1cVar = x1cVar2;
            }
            p2.c(x1cVar);
            Object obj3 = x1cVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = av5.b(hashMap);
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
        fi9 fi9Var = this.e;
        if (z) {
            return this.g[fi9Var.d - 1];
        }
        return fi9Var.d - 1;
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
    public final x1c f(int i, x1c x1cVar, boolean z) {
        x1c x1cVar2 = (x1c) this.f.get(i);
        Object obj = x1cVar2.a;
        Object obj2 = x1cVar2.b;
        int i2 = x1cVar2.c;
        long j = x1cVar2.d;
        long j2 = x1cVar2.e;
        ha haVar = ha.c;
        x1cVar.h(obj, obj2, i2, j, j2, x1cVar2.f);
        return x1cVar;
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
        Object obj = ((x1c) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final z1c m(int i, z1c z1cVar, long j) {
        z1c z1cVar2 = (z1c) this.e.get(i);
        z1cVar.b(z1cVar2.a, z1cVar2.b, z1cVar2.c, z1cVar2.d, z1cVar2.e, z1cVar2.f, z1cVar2.g, z1cVar2.h, z1cVar2.i, z1cVar2.k, z1cVar2.l, z1cVar2.m, z1cVar2.n, z1cVar2.o);
        z1cVar.j = z1cVar2.j;
        return z1cVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
