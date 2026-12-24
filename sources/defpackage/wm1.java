package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class wm1 extends rha {
    public final a41 g;
    public final AtomicReferenceArray h;

    public wm1(long j, wm1 wm1Var, a41 a41Var, int i) {
        super(j, wm1Var, i);
        this.g = a41Var;
        this.h = new AtomicReferenceArray(c41.b << 1);
    }

    @Override
    public final int g() {
        return c41.b;
    }

    @Override
    public final void h(int r5, defpackage.k23 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm1.h(int, k23):void");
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
            a41 a41Var = this.g;
            a41Var.getClass();
            a41Var.F((this.d * c41.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, e36 e36Var) {
        this.h.set((i << 1) + 1, e36Var);
    }
}
