package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class xye extends zye {
    public final wd9 e;
    public final wd9 f;
    public final int[] g;
    public final int[] h;
    public final zr5 i;

    public xye(wd9 wd9Var, wd9 wd9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        wd9 wd9Var3 = wd9Var;
        int i3 = wd9Var3.d;
        int i4 = wd9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        tr5 p = vr5.p();
        int i7 = 0;
        while (i7 < i4) {
            yye yyeVar = (yye) wd9Var3.get(i7);
            if (i4 > i5 && Objects.equals(yyeVar.a, yye.p)) {
                yye yyeVar2 = new yye();
                i = i7;
                i2 = i4;
                yyeVar2.b(new Object(), yyeVar.b, yyeVar.c, yyeVar.d, yyeVar.e, yyeVar.f, yyeVar.g, yyeVar.h, yyeVar.i, yyeVar.k, yyeVar.l, yyeVar.m, yyeVar.n, yyeVar.o);
                yyeVar2.j = yyeVar.j;
                yyeVar = yyeVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(yyeVar);
            i7 = i + 1;
            wd9Var3 = wd9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.g();
        tr5 p2 = vr5.p();
        HashMap hashMap = new HashMap(h3i.a(wd9Var2.d));
        for (int i8 = 0; i8 < wd9Var2.d; i8++) {
            wye wyeVar = (wye) wd9Var2.get(i8);
            if (wyeVar.b == null) {
                wye wyeVar2 = new wye();
                Object obj = wyeVar.a;
                Object obj2 = new Object();
                int i9 = wyeVar.c;
                long j = wyeVar.d;
                long j2 = wyeVar.e;
                ha haVar = ha.c;
                wyeVar2.h(obj, obj2, i9, j, j2, wyeVar.f);
                wyeVar = wyeVar2;
            }
            p2.c(wyeVar);
            Object obj3 = wyeVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.g();
        this.i = zr5.b(hashMap);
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
        wd9 wd9Var = this.e;
        if (z) {
            return this.g[wd9Var.d - 1];
        }
        return wd9Var.d - 1;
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
    public final wye f(int i, wye wyeVar, boolean z) {
        wye wyeVar2 = (wye) this.f.get(i);
        Object obj = wyeVar2.a;
        Object obj2 = wyeVar2.b;
        int i2 = wyeVar2.c;
        long j = wyeVar2.d;
        long j2 = wyeVar2.e;
        ha haVar = ha.c;
        wyeVar.h(obj, obj2, i2, j, j2, wyeVar2.f);
        return wyeVar;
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
        Object obj = ((wye) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final yye m(int i, yye yyeVar, long j) {
        yye yyeVar2 = (yye) this.e.get(i);
        yyeVar.b(yyeVar2.a, yyeVar2.b, yyeVar2.c, yyeVar2.d, yyeVar2.e, yyeVar2.f, yyeVar2.g, yyeVar2.h, yyeVar2.i, yyeVar2.k, yyeVar2.l, yyeVar2.m, yyeVar2.n, yyeVar2.o);
        yyeVar.j = yyeVar2.j;
        return yyeVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
