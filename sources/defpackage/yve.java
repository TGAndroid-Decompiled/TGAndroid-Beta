package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class yve extends oaf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public yve(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(e9f e9fVar, e9f e9fVar2) {
        this.b.lazySet(e9fVar, e9fVar2);
    }

    @Override
    public final void b(e9f e9fVar, Thread thread) {
        this.a.lazySet(e9fVar, thread);
    }

    @Override
    public final boolean c(eef eefVar, mle mleVar, mle mleVar2) {
        return xbf.a(this.d, eefVar, mleVar, mleVar2);
    }

    @Override
    public final boolean d(eef eefVar, Object obj, Object obj2) {
        return xbf.a(this.e, eefVar, obj, obj2);
    }

    @Override
    public final boolean e(eef eefVar, e9f e9fVar, e9f e9fVar2) {
        return xbf.a(this.c, eefVar, e9fVar, e9fVar2);
    }
}
