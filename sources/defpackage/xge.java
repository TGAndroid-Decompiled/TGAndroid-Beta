package defpackage;

import java.util.AbstractMap;
public final class xge extends dfe {
    public final dhe r;

    public xge(dhe dheVar) {
        super((byte) 5);
        this.r = dheVar;
    }

    @Override
    public final Object get(int i) {
        dhe dheVar = this.r;
        ddf.a(i, dheVar.x);
        Object[] objArr = dheVar.w;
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
