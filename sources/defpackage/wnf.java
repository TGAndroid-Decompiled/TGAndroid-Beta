package defpackage;

import java.util.AbstractMap;
public final class wnf extends tef {
    public final iof h;

    public wnf(iof iofVar) {
        super((byte) 2);
        this.h = iofVar;
    }

    @Override
    public final Object get(int i) {
        iof iofVar = this.h;
        g9f.a(i, iofVar.r ? 1 : 0);
        Object[] objArr = iofVar.n;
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
