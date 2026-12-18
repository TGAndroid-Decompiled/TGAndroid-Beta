package defpackage;

import java.util.AbstractMap;
public final class z7g extends j5g {
    public final mvd h;

    public z7g(mvd mvdVar) {
        super((byte) 3);
        this.h = mvdVar;
    }

    @Override
    public final Object get(int i) {
        mvd mvdVar = this.h;
        suf.a(i, mvdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = mvdVar.n;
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
