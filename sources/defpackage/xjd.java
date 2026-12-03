package defpackage;

import java.util.Iterator;
public final class xjd extends bjd {
    public final transient fkd r;
    public final transient ckd s;

    public xjd(fkd fkdVar, ckd ckdVar) {
        super((byte) 2);
        this.r = fkdVar;
        this.s = ckdVar;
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
