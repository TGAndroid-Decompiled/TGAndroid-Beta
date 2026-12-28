package defpackage;

import java.util.Iterator;
public final class wag extends aag {
    public final transient dbg r;
    public final transient abg s;

    public wag(dbg dbgVar, abg abgVar) {
        super((byte) 2);
        this.r = dbgVar;
        this.s = abgVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.r.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.s.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.s.p(objArr);
    }

    @Override
    public final int size() {
        return this.r.h;
    }
}
