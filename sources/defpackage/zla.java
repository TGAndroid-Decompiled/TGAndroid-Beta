package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class zla extends rga {
    public final AtomicReferenceArray g;

    public zla(long j, zla zlaVar, int i) {
        super(j, zlaVar, i);
        this.g = new AtomicReferenceArray(yla.f);
    }

    @Override
    public final int g() {
        return yla.f;
    }

    @Override
    public final void h(int i, i23 i23Var) {
        this.g.set(i, yla.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
