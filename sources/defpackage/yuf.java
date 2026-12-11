package defpackage;

import java.util.Iterator;
public final class yuf extends gqf {
    public final transient ovf h;
    public final transient hvf n;

    public yuf(ovf ovfVar, hvf hvfVar) {
        super((byte) 2);
        this.h = ovfVar;
        this.n = hvfVar;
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
