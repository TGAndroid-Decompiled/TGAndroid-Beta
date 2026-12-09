package defpackage;

import java.util.AbstractMap;
public final class wwd extends tvd {
    public final cxd r;

    public wwd(cxd cxdVar) {
        super((byte) 4);
        this.r = cxdVar;
    }

    @Override
    public final Object get(int i) {
        kxd kxdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(kxdVar.c.x.get(i), kxdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
