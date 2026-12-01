package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class ylf extends tef {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public ylf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final xlf a(dmf dmfVar) {
        return (xlf) this.d.getAndSet(dmfVar, xlf.d);
    }

    @Override
    public final bmf b(dmf dmfVar) {
        return (bmf) this.c.getAndSet(dmfVar, bmf.c);
    }

    @Override
    public final void c(bmf bmfVar, bmf bmfVar2) {
        this.b.lazySet(bmfVar, bmfVar2);
    }

    @Override
    public final void d(bmf bmfVar, Thread thread) {
        this.a.lazySet(bmfVar, thread);
    }

    @Override
    public final boolean e(dmf dmfVar, xlf xlfVar, xlf xlfVar2) {
        return vef.a(this.d, dmfVar, xlfVar, xlfVar2);
    }

    @Override
    public final boolean f(dmf dmfVar, Object obj, Object obj2) {
        return vef.a(this.e, dmfVar, obj, obj2);
    }

    @Override
    public final boolean g(dmf dmfVar, bmf bmfVar, bmf bmfVar2) {
        return vef.a(this.c, dmfVar, bmfVar, bmfVar2);
    }
}
