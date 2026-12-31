package defpackage;

import java.util.Iterator;
public final class yjh extends cih {
    public final transient kkh s;
    public final transient ekh w;

    public yjh(kkh kkhVar, ekh ekhVar) {
        super((byte) 5);
        this.s = kkhVar;
        this.w = ekhVar;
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
