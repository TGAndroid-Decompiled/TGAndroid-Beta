package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class zxe extends scf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public zxe(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final void a(hbf hbfVar, hbf hbfVar2) {
        this.b.lazySet(hbfVar, hbfVar2);
    }

    @Override
    public final void b(hbf hbfVar, Thread thread) {
        this.a.lazySet(hbfVar, thread);
    }

    @Override
    public final boolean c(hgf hgfVar, one oneVar, one oneVar2) {
        return bef.a(this.d, hgfVar, oneVar, oneVar2);
    }

    @Override
    public final boolean d(hgf hgfVar, Object obj, Object obj2) {
        return bef.a(this.e, hgfVar, obj, obj2);
    }

    @Override
    public final boolean e(hgf hgfVar, hbf hbfVar, hbf hbfVar2) {
        return bef.a(this.c, hgfVar, hbfVar, hbfVar2);
    }
}
