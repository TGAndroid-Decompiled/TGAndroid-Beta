package defpackage;

import java.util.Iterator;
public final class xvd extends ntd {
    public final transient gwd c;
    public final transient awd d;

    public xvd(gwd gwdVar, awd awdVar) {
        this.c = gwdVar;
        this.d = awdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.c.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final int h(Object[] objArr) {
        return this.d.h(objArr);
    }

    @Override
    public final Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override
    public final vsd k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
