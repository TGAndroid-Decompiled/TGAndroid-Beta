package defpackage;

import java.util.Iterator;
public final class zzd extends dzd {
    public final transient g0e r;
    public final transient d0e s;

    public zzd(g0e g0eVar, d0e d0eVar) {
        super((byte) 2);
        this.r = g0eVar;
        this.s = d0eVar;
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
