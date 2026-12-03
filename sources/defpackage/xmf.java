package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class xmf extends sff {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public xmf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final wmf a(cnf cnfVar) {
        return (wmf) this.d.getAndSet(cnfVar, wmf.d);
    }

    @Override
    public final anf b(cnf cnfVar) {
        return (anf) this.c.getAndSet(cnfVar, anf.c);
    }

    @Override
    public final void c(anf anfVar, anf anfVar2) {
        this.b.lazySet(anfVar, anfVar2);
    }

    @Override
    public final void d(anf anfVar, Thread thread) {
        this.a.lazySet(anfVar, thread);
    }

    @Override
    public final boolean e(cnf cnfVar, wmf wmfVar, wmf wmfVar2) {
        return uff.a(this.d, cnfVar, wmfVar, wmfVar2);
    }

    @Override
    public final boolean f(cnf cnfVar, Object obj, Object obj2) {
        return uff.a(this.e, cnfVar, obj, obj2);
    }

    @Override
    public final boolean g(cnf cnfVar, anf anfVar, anf anfVar2) {
        return uff.a(this.c, cnfVar, anfVar, anfVar2);
    }
}
