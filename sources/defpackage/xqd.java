package defpackage;

import java.util.AbstractMap;
public final class xqd extends znd {
    public final brd h;

    public xqd(brd brdVar) {
        super((byte) 1);
        this.h = brdVar;
    }

    @Override
    public final Object get(int i) {
        brd brdVar = this.h;
        agf.a(i, brdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = brdVar.n;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}
