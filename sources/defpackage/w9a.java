package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
public final class w9a extends r4a {
    public final AtomicReferenceArray g;

    public w9a(long j, w9a w9aVar, int i) {
        super(j, w9aVar, i);
        this.g = new AtomicReferenceArray(v9a.f);
    }

    @Override
    public final int g() {
        return v9a.f;
    }

    @Override
    public final void h(int i, jz2 jz2Var) {
        this.g.set(i, v9a.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.d + ", hashCode=" + hashCode() + ']';
    }
}
