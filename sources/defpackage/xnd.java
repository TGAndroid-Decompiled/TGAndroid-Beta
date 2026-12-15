package defpackage;

import java.util.Iterator;
public final class xnd extends bnd {
    public final transient fod r;
    public final transient cod s;

    public xnd(fod fodVar, cod codVar) {
        super((byte) 2);
        this.r = fodVar;
        this.s = codVar;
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
