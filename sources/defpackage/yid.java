package defpackage;

import java.util.Iterator;
public final class yid extends cid {
    public final transient gjd r;
    public final transient djd s;

    public yid(gjd gjdVar, djd djdVar) {
        super((byte) 2);
        this.r = gjdVar;
        this.s = djdVar;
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
