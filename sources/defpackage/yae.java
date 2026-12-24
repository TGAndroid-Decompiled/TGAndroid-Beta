package defpackage;

import java.util.Iterator;
public final class yae extends o8e {
    public final transient hbe c;
    public final transient bbe d;

    public yae(hbe hbeVar, bbe bbeVar) {
        this.c = hbeVar;
        this.d = bbeVar;
    }

    @Override
    public final int c(Object[] objArr) {
        return this.d.c(objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        if (this.c.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Iterator iterator() {
        return this.d.listIterator(0);
    }

    @Override
    public final v7e k() {
        return this.d;
    }

    @Override
    public final int size() {
        return this.c.h;
    }
}
