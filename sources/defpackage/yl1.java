package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class yl1 extends bga {
    public final a31 g;
    public final AtomicReferenceArray h;

    public yl1(long j, yl1 yl1Var, a31 a31Var, int i) {
        super(j, yl1Var, i);
        this.g = a31Var;
        this.h = new AtomicReferenceArray(c31.b << 1);
    }

    @Override
    public final int g() {
        return c31.b;
    }

    @Override
    public final void h(int r5, defpackage.i13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl1.h(int, i13):void");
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
            a31 a31Var = this.g;
            a31Var.getClass();
            a31Var.F((this.d * c31.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, cv3 cv3Var) {
        this.h.set((i << 1) + 1, cv3Var);
    }
}
