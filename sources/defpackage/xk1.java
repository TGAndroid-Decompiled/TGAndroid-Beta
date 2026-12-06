package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class xk1 extends k6a {
    public final d21 g;
    public final AtomicReferenceArray h;

    public xk1(long j, xk1 xk1Var, d21 d21Var, int i) {
        super(j, xk1Var, i);
        this.g = d21Var;
        this.h = new AtomicReferenceArray(f21.b << 1);
    }

    @Override
    public final int g() {
        return f21.b;
    }

    @Override
    public final void h(int r5, defpackage.oz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk1.h(int, oz2):void");
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i2 = (i << 1) + 1;
        do {
            atomicReferenceArray = this.h;
            if (atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i2) == obj);
        return false;
    }

    public final Object l(int i) {
        return this.h.get((i << 1) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            d21 d21Var = this.g;
            d21Var.getClass();
            d21Var.F((this.d * f21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, xu5 xu5Var) {
        this.h.set((i << 1) + 1, xu5Var);
    }
}
