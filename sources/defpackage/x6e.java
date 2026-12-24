package defpackage;

import java.util.Iterator;
public final class x6e extends p3e {
    public final transient d7e h;
    public final transient a7e n;

    public x6e(d7e d7eVar, a7e a7eVar) {
        super((byte) 0);
        this.h = d7eVar;
        this.n = a7eVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.n.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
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
