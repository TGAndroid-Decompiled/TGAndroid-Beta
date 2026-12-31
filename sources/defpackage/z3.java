package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class z3 extends lzg {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public z3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final boolean a(d4 d4Var, y3 y3Var, y3 y3Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(d4Var, y3Var, y3Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(d4Var) == y3Var);
        return false;
    }

    @Override
    public final boolean b(d4 d4Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(d4Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(d4Var) == obj);
        return false;
    }

    @Override
    public final boolean c(d4 d4Var, c4 c4Var, c4 c4Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(d4Var, c4Var, c4Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(d4Var) == c4Var);
        return false;
    }

    @Override
    public final void d(c4 c4Var, c4 c4Var2) {
        this.b.lazySet(c4Var, c4Var2);
    }

    @Override
    public final void e(c4 c4Var, Thread thread) {
        this.a.lazySet(c4Var, thread);
    }
}
