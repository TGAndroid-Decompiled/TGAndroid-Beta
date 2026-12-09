package defpackage;

import java.util.AbstractMap;
public final class vvf extends etf {
    public final ajd h;

    public vvf(ajd ajdVar) {
        super((byte) 3);
        this.h = ajdVar;
    }

    @Override
    public final Object get(int i) {
        ajd ajdVar = this.h;
        nhf.a(i, ajdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = ajdVar.n;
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
