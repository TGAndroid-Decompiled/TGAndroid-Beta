package defpackage;

import java.util.AbstractMap;
public final class xld extends cid {
    public final cmd h;

    public xld(cmd cmdVar) {
        super((byte) 0);
        this.h = cmdVar;
    }

    @Override
    public final Object get(int i) {
        cmd cmdVar = this.h;
        oaf.a(i, cmdVar.r ? 1 : 0);
        Object[] objArr = cmdVar.n;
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
