package defpackage;

import java.util.Iterator;
public final class yed extends oqf {
    public final transient kfd h;
    public final transient afd n;

    public yed(kfd kfdVar, afd afdVar) {
        super((byte) 3);
        this.h = kfdVar;
        this.n = afdVar;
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
