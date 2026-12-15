package defpackage;

import java.util.AbstractMap;
public final class zvf extends vmf {
    public final lwf h;

    public zvf(lwf lwfVar) {
        super((byte) 2);
        this.h = lwfVar;
    }

    @Override
    public final Object get(int i) {
        lwf lwfVar = this.h;
        phf.a(i, lwfVar.r ? 1 : 0);
        Object[] objArr = lwfVar.n;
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
