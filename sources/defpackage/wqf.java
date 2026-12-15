package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class wqf extends zjf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public wqf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final vqf a(brf brfVar) {
        return (vqf) this.d.getAndSet(brfVar, vqf.d);
    }

    @Override
    public final zqf b(brf brfVar) {
        return (zqf) this.c.getAndSet(brfVar, zqf.c);
    }

    @Override
    public final void c(zqf zqfVar, zqf zqfVar2) {
        this.b.lazySet(zqfVar, zqfVar2);
    }

    @Override
    public final void d(zqf zqfVar, Thread thread) {
        this.a.lazySet(zqfVar, thread);
    }

    @Override
    public final boolean e(brf brfVar, vqf vqfVar, vqf vqfVar2) {
        return rkf.b(this.d, brfVar, vqfVar, vqfVar2);
    }

    @Override
    public final boolean f(brf brfVar, Object obj, Object obj2) {
        return rkf.b(this.e, brfVar, obj, obj2);
    }

    @Override
    public final boolean g(brf brfVar, zqf zqfVar, zqf zqfVar2) {
        return rkf.b(this.c, brfVar, zqfVar, zqfVar2);
    }
}
