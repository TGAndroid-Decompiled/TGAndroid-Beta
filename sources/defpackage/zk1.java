package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class zk1 extends y6a {
    public final i21 g;
    public final AtomicReferenceArray h;

    public zk1(long j, zk1 zk1Var, i21 i21Var, int i) {
        super(j, zk1Var, i);
        this.g = i21Var;
        this.h = new AtomicReferenceArray(k21.b << 1);
    }

    @Override
    public final int g() {
        return k21.b;
    }

    @Override
    public final void h(int r5, defpackage.qz2 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk1.h(int, qz2):void");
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
            i21 i21Var = this.g;
            i21Var.getClass();
            i21Var.F((this.d * k21.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.h.set(i << 1, obj);
    }

    public final void o(int i, qv2 qv2Var) {
        this.h.set((i << 1) + 1, qv2Var);
    }
}
