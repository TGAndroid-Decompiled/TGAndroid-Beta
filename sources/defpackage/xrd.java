package defpackage;

import java.util.Iterator;
public final class xrd extends nod {
    public final transient dsd h;
    public final transient asd n;

    public xrd(dsd dsdVar, asd asdVar) {
        super((byte) 0);
        this.h = dsdVar;
        this.n = asdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.h.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return this.n.h(objArr);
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
