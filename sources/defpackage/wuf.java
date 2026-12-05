package defpackage;

import java.util.AbstractMap;
public final class wuf extends fsf {
    public final bid h;

    public wuf(bid bidVar) {
        super((byte) 3);
        this.h = bidVar;
    }

    @Override
    public final Object get(int i) {
        bid bidVar = this.h;
        hgf.a(i, bidVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = bidVar.n;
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
