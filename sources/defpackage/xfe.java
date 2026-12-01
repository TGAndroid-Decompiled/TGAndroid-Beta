package defpackage;

import java.util.AbstractMap;
public final class xfe extends dee {
    public final dge r;

    public xfe(dge dgeVar) {
        super((byte) 5);
        this.r = dgeVar;
    }

    @Override
    public final Object get(int i) {
        dge dgeVar = this.r;
        ccf.a(i, dgeVar.x);
        Object[] objArr = dgeVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override
    public final int size() {
        return this.r.x;
    }
}
