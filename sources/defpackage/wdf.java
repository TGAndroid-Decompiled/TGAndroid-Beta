package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class wdf extends dtf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public wdf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(crf crfVar, crf crfVar2) {
        this.b.lazySet(crfVar, crfVar2);
    }

    @Override
    public final void b(crf crfVar, Thread thread) {
        this.a.lazySet(crfVar, thread);
    }

    @Override
    public final boolean c(dwf dwfVar, l3f l3fVar, l3f l3fVar2) {
        return rvf.a(this.d, dwfVar, l3fVar, l3fVar2);
    }

    @Override
    public final boolean d(dwf dwfVar, Object obj, Object obj2) {
        return rvf.a(this.e, dwfVar, obj, obj2);
    }

    @Override
    public final boolean e(dwf dwfVar, crf crfVar, crf crfVar2) {
        return rvf.a(this.c, dwfVar, crfVar, crfVar2);
    }
}
