package defpackage;

import java.util.Iterator;
public final class xge extends afe {
    public final transient jhe s;
    public final transient dhe w;

    public xge(jhe jheVar, dhe dheVar) {
        super((byte) 5);
        this.s = jheVar;
        this.w = dheVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.s.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override
    public final int p(Object[] objArr) {
        return this.w.p(objArr);
    }

    @Override
    public final int size() {
        return this.s.h;
    }
}
