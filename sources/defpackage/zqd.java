package defpackage;

import java.util.AbstractMap;
public final class zqd extends xpd {
    public final frd r;

    public zqd(frd frdVar) {
        super((byte) 4);
        this.r = frdVar;
    }

    @Override
    public final Object get(int i) {
        nrd nrdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(nrdVar.c.x.get(i), nrdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
