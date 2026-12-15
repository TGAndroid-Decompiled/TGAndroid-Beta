package defpackage;

import java.util.AbstractMap;
public final class vyd extends sxd {
    public final bzd r;

    public vyd(bzd bzdVar) {
        super((byte) 4);
        this.r = bzdVar;
    }

    @Override
    public final Object get(int i) {
        jzd jzdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(jzdVar.c.x.get(i), jzdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
