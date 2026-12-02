package defpackage;

import java.util.Iterator;
public final class whe extends zfe {
    public final transient iie s;
    public final transient cie w;

    public whe(iie iieVar, cie cieVar) {
        super((byte) 5);
        this.s = iieVar;
        this.w = cieVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.s.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.w.p(objArr);
    }

    @Override
    public final int size() {
        return this.s.h;
    }
}
