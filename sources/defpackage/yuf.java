package defpackage;

import java.util.AbstractMap;
public final class yuf extends vtf {
    public final evf r;

    public yuf(evf evfVar) {
        super((byte) 4);
        this.r = evfVar;
    }

    @Override
    public final Object get(int i) {
        mvf mvfVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(mvfVar.c.x.get(i), mvfVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
