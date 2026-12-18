package defpackage;

import java.util.Iterator;
public final class y5e extends e3e {
    public final transient i6e h;
    public final transient c6e n;

    public y5e(i6e i6eVar, c6e c6eVar) {
        super((byte) 1);
        this.h = i6eVar;
        this.n = c6eVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int f(Object[] objArr) {
        return this.n.f(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.n.listIterator(0);
    }

    @Override
    public final int size() {
        this.h.getClass();
        return 1;
    }
}
