package defpackage;

import java.util.Iterator;
public final class wge extends zee {
    public final transient ihe s;
    public final transient che w;

    public wge(ihe iheVar, che cheVar) {
        super((byte) 5);
        this.s = iheVar;
        this.w = cheVar;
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
