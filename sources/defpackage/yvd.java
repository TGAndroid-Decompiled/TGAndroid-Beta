package defpackage;

import java.util.AbstractMap;
public final class yvd extends wud {
    public final ewd r;

    public yvd(ewd ewdVar) {
        super((byte) 4);
        this.r = ewdVar;
    }

    @Override
    public final Object get(int i) {
        mwd mwdVar = this.r.s;
        return new AbstractMap.SimpleImmutableEntry(mwdVar.c.x.get(i), mwdVar.d.get(i));
    }

    @Override
    public final int size() {
        return this.r.s.d.size();
    }
}
