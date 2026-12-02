package defpackage;

import java.util.Iterator;
public final class yjd extends cjd {
    public final transient gkd r;
    public final transient dkd s;

    public yjd(gkd gkdVar, dkd dkdVar) {
        super((byte) 2);
        this.r = gkdVar;
        this.s = dkdVar;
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
