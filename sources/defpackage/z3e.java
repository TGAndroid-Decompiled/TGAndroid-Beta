package defpackage;

import java.util.AbstractMap;
public final class z3e extends g0e {
    public final e4e h;

    public z3e(e4e e4eVar) {
        super((byte) 0);
        this.h = e4eVar;
    }

    @Override
    public final Object get(int i) {
        e4e e4eVar = this.h;
        juf.a(i, e4eVar.r ? 1 : 0);
        Object[] objArr = e4eVar.n;
        int i2 = i << 1;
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
