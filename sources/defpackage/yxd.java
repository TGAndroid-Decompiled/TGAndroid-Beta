package defpackage;

import java.util.Iterator;
public final class yxd extends ovd {
    public final transient iyd c;
    public final transient cyd d;

    public yxd(iyd iydVar, cyd cydVar) {
        this.c = iydVar;
        this.d = cydVar;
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
    public final wud k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
