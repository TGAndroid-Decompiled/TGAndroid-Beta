package defpackage;

import java.util.AbstractMap;
public final class xqd extends bnd {
    public final crd h;

    public xqd(crd crdVar) {
        super((byte) 0);
        this.h = crdVar;
    }

    @Override
    public final Object get(int i) {
        crd crdVar = this.h;
        xff.a(i, crdVar.r ? 1 : 0);
        Object[] objArr = crdVar.n;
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
