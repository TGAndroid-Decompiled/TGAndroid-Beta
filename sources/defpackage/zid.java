package defpackage;

import java.util.Iterator;
public final class zid extends did {
    public final transient hjd r;
    public final transient ejd s;

    public zid(hjd hjdVar, ejd ejdVar) {
        super((byte) 2);
        this.r = hjdVar;
        this.s = ejdVar;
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
