package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class x6a extends s1a {
    public final AtomicReferenceArray g;

    public x6a(long j, x6a x6aVar, int i) {
        super(j, x6aVar, i);
        this.g = new AtomicReferenceArray(w6a.f);
    }

    @Override
    public final int g() {
        return w6a.f;
    }

    @Override
    public final void h(int i, vx2 vx2Var) {
        this.g.set(i, w6a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
