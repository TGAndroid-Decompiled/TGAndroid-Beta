package defpackage;

import java.util.Iterator;
public final class w9g extends f5g {
    public final transient mag h;
    public final transient fag n;

    public w9g(mag magVar, fag fagVar) {
        super((byte) 2);
        this.h = magVar;
        this.n = fagVar;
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
