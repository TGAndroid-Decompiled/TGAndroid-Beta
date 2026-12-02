package defpackage;

import j$.util.Objects;
import java.util.HashMap;
public final class vxb extends xxb {
    public final te9 e;
    public final te9 f;
    public final int[] g;
    public final int[] h;
    public final ns5 i;

    public vxb(te9 te9Var, te9 te9Var2, int[] iArr) {
        boolean z;
        int i;
        int i2;
        te9 te9Var3 = te9Var;
        int i3 = te9Var3.d;
        int i4 = te9Var3.d;
        int i5 = 1;
        if (i3 == iArr.length) {
            z = true;
        } else {
            z = false;
        }
        w2f.f(z);
        this.g = iArr;
        this.h = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            this.h[iArr[i6]] = i6;
        }
        gs5 p = js5.p();
        int i7 = 0;
        while (i7 < i4) {
            wxb wxbVar = (wxb) te9Var3.get(i7);
            if (i4 > i5 && Objects.equals(wxbVar.a, wxb.p)) {
                wxb wxbVar2 = new wxb();
                i = i7;
                i2 = i4;
                wxbVar2.b(new Object(), wxbVar.b, wxbVar.c, wxbVar.d, wxbVar.e, wxbVar.f, wxbVar.g, wxbVar.h, wxbVar.i, wxbVar.k, wxbVar.l, wxbVar.m, wxbVar.n, wxbVar.o);
                wxbVar2.j = wxbVar.j;
                wxbVar = wxbVar2;
            } else {
                i = i7;
                i2 = i4;
            }
            p.c(wxbVar);
            i7 = i + 1;
            te9Var3 = te9Var;
            i4 = i2;
            i5 = 1;
        }
        this.e = p.f();
        gs5 p2 = js5.p();
        HashMap hashMap = new HashMap(uze.a(te9Var2.d));
        for (int i8 = 0; i8 < te9Var2.d; i8++) {
            uxb uxbVar = (uxb) te9Var2.get(i8);
            if (uxbVar.b == null) {
                uxb uxbVar2 = new uxb();
                Object obj = uxbVar.a;
                Object obj2 = new Object();
                int i9 = uxbVar.c;
                long j = uxbVar.d;
                long j2 = uxbVar.e;
                ea eaVar = ea.c;
                uxbVar2.h(obj, obj2, i9, j, j2, uxbVar.f);
                uxbVar = uxbVar2;
            }
            p2.c(uxbVar);
            Object obj3 = uxbVar.b;
            obj3.getClass();
            if (!hashMap.containsKey(obj3)) {
                hashMap.put(obj3, Integer.valueOf(i8));
            }
        }
        this.f = p2.f();
        this.i = ns5.b(hashMap);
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
        te9 te9Var = this.e;
        if (z) {
            return this.g[te9Var.d - 1];
        }
        return te9Var.d - 1;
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
    public final uxb f(int i, uxb uxbVar, boolean z) {
        uxb uxbVar2 = (uxb) this.f.get(i);
        Object obj = uxbVar2.a;
        Object obj2 = uxbVar2.b;
        int i2 = uxbVar2.c;
        long j = uxbVar2.d;
        long j2 = uxbVar2.e;
        ea eaVar = ea.c;
        uxbVar.h(obj, obj2, i2, j, j2, uxbVar2.f);
        return uxbVar;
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
        Object obj = ((uxb) this.f.get(i)).b;
        obj.getClass();
        return obj;
    }

    @Override
    public final wxb m(int i, wxb wxbVar, long j) {
        wxb wxbVar2 = (wxb) this.e.get(i);
        wxbVar.b(wxbVar2.a, wxbVar2.b, wxbVar2.c, wxbVar2.d, wxbVar2.e, wxbVar2.f, wxbVar2.g, wxbVar2.h, wxbVar2.i, wxbVar2.k, wxbVar2.l, wxbVar2.m, wxbVar2.n, wxbVar2.o);
        wxbVar.j = wxbVar2.j;
        return wxbVar;
    }

    @Override
    public final int o() {
        return this.e.d;
    }
}
