package defpackage;

import java.util.AbstractMap;
public final class wqd extends ynd {
    public final ard h;

    public wqd(ard ardVar) {
        super((byte) 1);
        this.h = ardVar;
    }

    @Override
    public final Object get(int i) {
        ard ardVar = this.h;
        zff.a(i, ardVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ardVar.n;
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
