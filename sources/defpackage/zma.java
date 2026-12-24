package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class zma extends rha {
    public final AtomicReferenceArray g;

    public zma(long j, zma zmaVar, int i) {
        super(j, zmaVar, i);
        this.g = new AtomicReferenceArray(yma.f);
    }

    @Override
    public final int g() {
        return yma.f;
    }

    @Override
    public final void h(int i, k23 k23Var) {
        this.g.set(i, yma.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
