package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class x9a extends s4a {
    public final AtomicReferenceArray g;

    public x9a(long j, x9a x9aVar, int i) {
        super(j, x9aVar, i);
        this.g = new AtomicReferenceArray(w9a.f);
    }

    @Override
    public final int g() {
        return w9a.f;
    }

    @Override
    public final void h(int i, jz2 jz2Var) {
        this.g.set(i, w9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
