package defpackage;

import java.util.AbstractMap;
public final class ypf extends inf {
    public final edd h;

    public ypf(edd eddVar) {
        super((byte) 3);
        this.h = eddVar;
    }

    @Override
    public final Object get(int i) {
        edd eddVar = this.h;
        abf.a(i, eddVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = eddVar.n;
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
