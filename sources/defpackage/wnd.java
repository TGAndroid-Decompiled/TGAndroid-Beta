package defpackage;

import java.util.Iterator;
public final class wnd extends cld {
    public final transient god h;
    public final transient aod n;

    public wnd(god godVar, aod aodVar) {
        super((byte) 1);
        this.h = godVar;
        this.n = aodVar;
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
