package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class xwe extends obf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public xwe(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(daf dafVar, daf dafVar2) {
        this.b.lazySet(dafVar, dafVar2);
    }

    @Override
    public final void b(daf dafVar, Thread thread) {
        this.a.lazySet(dafVar, thread);
    }

    @Override
    public final boolean c(dff dffVar, lme lmeVar, lme lmeVar2) {
        return xcf.a(this.d, dffVar, lmeVar, lmeVar2);
    }

    @Override
    public final boolean d(dff dffVar, Object obj, Object obj2) {
        return xcf.a(this.e, dffVar, obj, obj2);
    }

    @Override
    public final boolean e(dff dffVar, daf dafVar, daf dafVar2) {
        return xcf.a(this.c, dffVar, dafVar, dafVar2);
    }
}
