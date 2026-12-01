package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class xlf extends sef {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public xlf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final wlf a(cmf cmfVar) {
        return (wlf) this.d.getAndSet(cmfVar, wlf.d);
    }

    @Override
    public final amf b(cmf cmfVar) {
        return (amf) this.c.getAndSet(cmfVar, amf.c);
    }

    @Override
    public final void c(amf amfVar, amf amfVar2) {
        this.b.lazySet(amfVar, amfVar2);
    }

    @Override
    public final void d(amf amfVar, Thread thread) {
        this.a.lazySet(amfVar, thread);
    }

    @Override
    public final boolean e(cmf cmfVar, wlf wlfVar, wlf wlfVar2) {
        return uef.a(this.d, cmfVar, wlfVar, wlfVar2);
    }

    @Override
    public final boolean f(cmf cmfVar, Object obj, Object obj2) {
        return uef.a(this.e, cmfVar, obj, obj2);
    }

    @Override
    public final boolean g(cmf cmfVar, amf amfVar, amf amfVar2) {
        return uef.a(this.c, cmfVar, amfVar, amfVar2);
    }
}
