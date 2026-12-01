package defpackage;

import java.util.AbstractMap;
public final class wpd extends ymd {
    public final aqd h;

    public wpd(aqd aqdVar) {
        super((byte) 1);
        this.h = aqdVar;
    }

    @Override
    public final Object get(int i) {
        aqd aqdVar = this.h;
        zef.a(i, aqdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = aqdVar.n;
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
