package defpackage;

import java.util.Iterator;
public final class ytd extends pqd {
    public final transient eud h;
    public final transient bud n;

    public ytd(eud eudVar, bud budVar) {
        super((byte) 0);
        this.h = eudVar;
        this.n = budVar;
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
