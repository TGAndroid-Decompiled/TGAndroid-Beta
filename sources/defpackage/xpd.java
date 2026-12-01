package defpackage;

import java.util.AbstractMap;
public final class xpd extends zmd {
    public final bqd h;

    public xpd(bqd bqdVar) {
        super((byte) 1);
        this.h = bqdVar;
    }

    @Override
    public final Object get(int i) {
        bqd bqdVar = this.h;
        aff.a(i, bqdVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = bqdVar.n;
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
