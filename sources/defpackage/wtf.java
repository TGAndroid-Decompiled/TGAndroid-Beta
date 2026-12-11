package defpackage;

import java.util.AbstractMap;
public final class wtf extends tkf {
    public final iuf h;

    public wtf(iuf iufVar) {
        super((byte) 2);
        this.h = iufVar;
    }

    @Override
    public final Object get(int i) {
        iuf iufVar = this.h;
        mff.a(i, iufVar.r ? 1 : 0);
        Object[] objArr = iufVar.n;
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
